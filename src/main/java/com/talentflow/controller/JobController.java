package com.talentflow.controller;

import com.talentflow.dto.Requests.CreateJobRequest;
import com.talentflow.dto.Requests.UpdateJobRequest;
import com.talentflow.dto.Requests.UpdateStatusRequest;
import com.talentflow.model.Job;
import com.talentflow.service.TalentFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {
    private final TalentFlowService service;
    public JobController(TalentFlowService service) { this.service = service; }

    @GetMapping
    public List<Job> list(@RequestParam(required = false) String status, @RequestParam(required = false) Long departmentId) {
        return service.listJobs(status, departmentId);
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Job create(@Valid @RequestBody CreateJobRequest req) { return service.createJob(req); }

    @GetMapping("/{id}")
    public Job get(@PathVariable Long id) { return service.getJob(id); }

    @PutMapping("/{id}")
    public Job update(@PathVariable Long id, @Valid @RequestBody UpdateJobRequest req) { return service.updateJob(id, req); }

    @PatchMapping("/{id}/status")
    public Job updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest req) {
        return service.updateJobStatus(id, req.status());
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteJob(id); }
}
