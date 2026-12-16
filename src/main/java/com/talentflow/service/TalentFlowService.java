package com.talentflow.service;

import com.talentflow.dto.Requests.*;
import com.talentflow.exception.DuplicateResourceException;
import com.talentflow.exception.InvalidStateTransitionException;
import com.talentflow.exception.ResourceNotFoundException;
import com.talentflow.model.*;
import com.talentflow.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@Transactional
public class TalentFlowService {

    private static final Set<String> VALID_ROLES = Set.of("RECRUITER", "HIRING_MANAGER", "ADMIN");
    private static final Set<String> VALID_JOB_STATUSES = Set.of("OPEN", "PAUSED", "CLOSED");
    private static final Set<String> VALID_OUTCOMES = Set.of("PENDING", "PASS", "FAIL");
    private static final Map<String, Set<String>> ALLOWED_APP_TRANSITIONS = Map.of(
        "APPLIED", Set.of("SCREENING", "REJECTED"),
        "SCREENING", Set.of("INTERVIEW", "REJECTED"),
        "INTERVIEW", Set.of("OFFER", "REJECTED"),
        "OFFER", Set.of("HIRED", "REJECTED"),
        "HIRED", Set.of(),
        "REJECTED", Set.of()
    );

    private final DepartmentRepository departmentRepo;
    private final UserRepository userRepo;
    private final JobRepository jobRepo;
    private final CandidateRepository candidateRepo;
    private final ApplicationRepository applicationRepo;
    private final InterviewRepository interviewRepo;

    public TalentFlowService(
        DepartmentRepository departmentRepo,
        UserRepository userRepo,
        JobRepository jobRepo,
        CandidateRepository candidateRepo,
        ApplicationRepository applicationRepo,
        InterviewRepository interviewRepo
    ) {
        this.departmentRepo = departmentRepo;
        this.userRepo = userRepo;
        this.jobRepo = jobRepo;
        this.candidateRepo = candidateRepo;
        this.applicationRepo = applicationRepo;
        this.interviewRepo = interviewRepo;
    }

    // --- Departments ---
    @Transactional(readOnly = true)
    public List<Department> listDepartments() { return departmentRepo.findAll(); }

    public Department createDepartment(CreateDepartmentRequest req) {
        if (departmentRepo.existsByNameIgnoreCase(req.name())) {
            throw new DuplicateResourceException("Department already exists: " + req.name());
        }
        Department dept = new Department();
        dept.setName(req.name().trim());
        dept.setCostCenter(req.costCenter().trim());
        return departmentRepo.save(dept);
    }

    @Transactional(readOnly = true)
    public Department getDepartment(Long id) {
        return departmentRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + id));
    }

    public void deleteDepartment(Long id) {
        Department dept = getDepartment(id);
        departmentRepo.delete(dept);
    }

    // --- Users ---
    @Transactional(readOnly = true)
    public List<User> listUsers() { return userRepo.findAll(); }

    public User createUser(CreateUserRequest req) {
        if (!VALID_ROLES.contains(req.role())) {
            throw new IllegalArgumentException("Invalid role: " + req.role());
        }
        if (userRepo.existsByEmailIgnoreCase(req.email())) {
            throw new DuplicateResourceException("User email already registered: " + req.email());
        }
        Department dept = getDepartment(req.departmentId());
        User user = new User();
        user.setFullName(req.fullName().trim());
        user.setEmail(req.email().trim().toLowerCase());
        user.setRole(req.role());
        user.setDepartment(dept);
        return userRepo.save(user);
    }

    @Transactional(readOnly = true)
    public User getUser(Long id) {
        return userRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public User updateUserRole(Long id, String role) {
        if (!VALID_ROLES.contains(role)) {
            throw new IllegalArgumentException("Invalid role: " + role);
        }
        User user = getUser(id);
        user.setRole(role);
        return userRepo.save(user);
    }

    // --- Jobs ---
    @Transactional(readOnly = true)
    public List<Job> listJobs(String status, Long departmentId) {
        if (status != null && !status.isBlank()) return jobRepo.findByStatus(status);
        if (departmentId != null) return jobRepo.findByDepartmentId(departmentId);
        return jobRepo.findAll();
    }

    public Job createJob(CreateJobRequest req) {
        Department dept = getDepartment(req.departmentId());
        User manager = getUser(req.hiringManagerId());
        Job job = new Job();
        job.setTitle(req.title().trim());
        job.setLocation(req.location().trim());
        job.setDescription(req.description().trim());
        job.setDepartment(dept);
        job.setHiringManager(manager);
        return jobRepo.save(job);
    }

    @Transactional(readOnly = true)
    public Job getJob(Long id) {
        return jobRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + id));
    }

    public Job updateJob(Long id, UpdateJobRequest req) {
        Job job = getJob(id);
        job.setTitle(req.title().trim());
        job.setLocation(req.location().trim());
        job.setDescription(req.description().trim());
        return jobRepo.save(job);
    }

    public Job updateJobStatus(Long id, String status) {
        if (!VALID_JOB_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid job status: " + status);
        }
        Job job = getJob(id);
        job.setStatus(status);
        return jobRepo.save(job);
    }

    public void deleteJob(Long id) {
        jobRepo.delete(getJob(id));
    }

    // --- Candidates ---
    @Transactional(readOnly = true)
    public List<Candidate> listCandidates(String email) {
        if (email != null && !email.isBlank()) {
            return candidateRepo.findByEmailIgnoreCase(email).map(List::of).orElse(List.of());
        }
        return candidateRepo.findAll();
    }

    public Candidate createCandidate(CandidateRequest req) {
        if (candidateRepo.existsByEmailIgnoreCase(req.email())) {
            throw new DuplicateResourceException("Candidate email already exists: " + req.email());
        }
        Candidate c = new Candidate();
        c.setFullName(req.fullName().trim());
        c.setEmail(req.email().trim().toLowerCase());
        c.setPhone(req.phone());
        c.setResumeUrl(req.resumeUrl());
        c.setYearsExperience(req.yearsExperience() == null ? 0 : req.yearsExperience());
        return candidateRepo.save(c);
    }

    @Transactional(readOnly = true)
    public Candidate getCandidate(Long id) {
        return candidateRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Candidate not found: " + id));
    }

    public Candidate updateCandidate(Long id, CandidateRequest req) {
        Candidate c = getCandidate(id);
        c.setFullName(req.fullName().trim());
        c.setPhone(req.phone());
        c.setResumeUrl(req.resumeUrl());
        if (req.yearsExperience() != null) c.setYearsExperience(req.yearsExperience());
        return candidateRepo.save(c);
    }

    // --- Applications ---
    @Transactional(readOnly = true)
    public List<Application> listApplications(Long jobId, String status) {
        if (jobId != null) return applicationRepo.findByJobId(jobId);
        if (status != null && !status.isBlank()) return applicationRepo.findByStatus(status);
        return applicationRepo.findAll();
    }

    public Application createApplication(CreateApplicationRequest req) {
        Job job = getJob(req.jobId());
        if (!"OPEN".equals(job.getStatus())) {
            throw new InvalidStateTransitionException("Cannot apply to a job with status: " + job.getStatus());
        }
        Candidate candidate = getCandidate(req.candidateId());
        if (applicationRepo.existsByJobIdAndCandidateId(job.getId(), candidate.getId())) {
            throw new DuplicateResourceException("Candidate has already applied for this job.");
        }
        Application app = new Application();
        app.setJob(job);
        app.setCandidate(candidate);
        app.setNotes(req.notes());
        return applicationRepo.save(app);
    }

    @Transactional(readOnly = true)
    public Application getApplication(Long id) {
        return applicationRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
    }

    public Application transitionApplicationStatus(Long id, String targetStatus) {
        Application app = getApplication(id);
        Set<String> allowed = ALLOWED_APP_TRANSITIONS.getOrDefault(app.getStatus(), Set.of());
        if (!allowed.contains(targetStatus)) {
            throw new InvalidStateTransitionException(
                "Invalid status transition from " + app.getStatus() + " to " + targetStatus
            );
        }
        app.setStatus(targetStatus);
        return applicationRepo.save(app);
    }

    // --- Interviews ---
    @Transactional(readOnly = true)
    public List<Interview> listInterviews(Long applicationId) {
        if (applicationId != null) return interviewRepo.findByApplicationId(applicationId);
        return interviewRepo.findAll();
    }

    public Interview scheduleInterview(CreateInterviewRequest req) {
        Application app = getApplication(req.applicationId());
        User interviewer = getUser(req.interviewerId());
        Interview iv = new Interview();
        iv.setApplication(app);
        iv.setInterviewer(interviewer);
        iv.setScheduledAt(req.scheduledAt());
        iv.setRoundName(req.roundName().trim());
        return interviewRepo.save(iv);
    }

    public Interview updateInterviewOutcome(Long id, UpdateInterviewOutcomeRequest req) {
        if (!VALID_OUTCOMES.contains(req.outcome())) {
            throw new IllegalArgumentException("Invalid interview outcome: " + req.outcome());
        }
        Interview iv = interviewRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Interview not found: " + id));
        iv.setOutcome(req.outcome());
        iv.setFeedback(req.feedback());
        return interviewRepo.save(iv);
    }
}
