# TalentFlow REST API Reference (24 Endpoints)

Base URL: `http://localhost:8080/api/v1`

## 1. Departments (`/departments`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/departments` | List all departments |
| `POST` | `/api/v1/departments` | Create a department (`409` on duplicate name) |
| `GET` | `/api/v1/departments/{id}` | Get department by ID (`404` if missing) |
| `DELETE` | `/api/v1/departments/{id}` | Delete department by ID |

## 2. Users (`/users`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/users` | List recruiters & hiring managers |
| `POST` | `/api/v1/users` | Create user (`409` on duplicate email) |
| `GET` | `/api/v1/users/{id}` | Get user by ID |
| `PATCH` | `/api/v1/users/{id}/role` | Update user role (`RECRUITER`, `HIRING_MANAGER`, `ADMIN`) |

## 3. Jobs (`/jobs`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/jobs` | List jobs (filterable by `status` or `departmentId`) |
| `POST` | `/api/v1/jobs` | Create job requisition |
| `GET` | `/api/v1/jobs/{id}` | Get job details |
| `PUT` | `/api/v1/jobs/{id}` | Update job title, location, or description |
| `PATCH` | `/api/v1/jobs/{id}/status` | Open, pause, or close a job |
| `DELETE` | `/api/v1/jobs/{id}` | Delete job requisition |

## 4. Candidates (`/candidates`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/candidates` | List/search candidates (optional `email` query) |
| `POST` | `/api/v1/candidates` | Register candidate (`409` on duplicate email) |
| `GET` | `/api/v1/candidates/{id}` | Get candidate profile |
| `PUT` | `/api/v1/candidates/{id}` | Update candidate profile |

## 5. Applications (`/applications`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/applications` | List applications (filterable by `jobId` or `status`) |
| `POST` | `/api/v1/applications` | Submit application (`409` if candidate already applied to job) |
| `GET` | `/api/v1/applications/{id}` | Get application details |
| `PATCH` | `/api/v1/applications/{id}/status` | Transition status (`422` on invalid transition) |

## 6. Interviews (`/interviews`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/interviews` | List interviews (optional `applicationId`) |
| `POST` | `/api/v1/interviews` | Schedule an interview for an application |
| `PATCH` | `/api/v1/interviews/{id}/outcome` | Record interview feedback & outcome (`PASS`, `FAIL`, `PENDING`) |
