-- 6 Normalized PostgreSQL Tables for TalentFlow ATS

CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    cost_center VARCHAR(32) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    role VARCHAR(32) NOT NULL CHECK (role IN ('RECRUITER', 'HIRING_MANAGER', 'ADMIN')),
    department_id BIGINT NOT NULL REFERENCES departments(id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE jobs (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(140) NOT NULL,
    location VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(24) NOT NULL DEFAULT 'OPEN' CHECK (status IN ('OPEN', 'PAUSED', 'CLOSED')),
    department_id BIGINT NOT NULL REFERENCES departments(id),
    hiring_manager_id BIGINT NOT NULL REFERENCES users(id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE candidates (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    phone VARCHAR(32),
    resume_url VARCHAR(255),
    years_experience INT NOT NULL DEFAULT 0 CHECK (years_experience >= 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE applications (
    id BIGSERIAL PRIMARY KEY,
    job_id BIGINT NOT NULL REFERENCES jobs(id) ON DELETE CASCADE,
    candidate_id BIGINT NOT NULL REFERENCES candidates(id) ON DELETE CASCADE,
    status VARCHAR(24) NOT NULL DEFAULT 'APPLIED'
        CHECK (status IN ('APPLIED', 'SCREENING', 'INTERVIEW', 'OFFER', 'HIRED', 'REJECTED')),
    notes TEXT,
    applied_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_application_job_candidate UNIQUE (job_id, candidate_id)
);

CREATE TABLE interviews (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL REFERENCES applications(id) ON DELETE CASCADE,
    interviewer_id BIGINT NOT NULL REFERENCES users(id),
    scheduled_at TIMESTAMP NOT NULL,
    round_name VARCHAR(64) NOT NULL,
    outcome VARCHAR(24) NOT NULL DEFAULT 'PENDING' CHECK (outcome IN ('PENDING', 'PASS', 'FAIL')),
    feedback TEXT
);

CREATE INDEX idx_jobs_department_status ON jobs (department_id, status);
CREATE INDEX idx_applications_job_status ON applications (job_id, status);
CREATE INDEX idx_interviews_application ON interviews (application_id);
