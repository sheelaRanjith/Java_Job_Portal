# Smart Job Portal System (Java Full Stack + Microservices)

## 1) Complete Project Folder Structure

```text
Java_Job_Portal/
├── backend/
│   ├── pom.xml
│   ├── auth-service/
│   ├── job-service/
│   ├── application-service/
│   └── api-gateway/
├── frontend/
│   ├── package.json
│   └── src/
│       ├── App.js
│       ├── context/AuthContext.js
│       ├── routes/ProtectedRoute.js
│       ├── services/api.js
│       └── pages/
├── mysql/schema.sql
├── docker/docker-compose.yml
└── README.md
```

## 2) Backend (Spring Boot + Security + JWT + JPA)

### Microservices
- **Auth Service (8081)**: registration/login, BCrypt password storage, JWT issuing, admin approval of employer.
- **Job Service (8082)**: create/update/delete jobs, job search, approve/reject jobs.
- **Application Service (8083)**: apply to job, PDF resume upload, status tracking, resume download.
- **API Gateway (8080)**: single entry point and routing.

### Core backend highlights
- Layered design: Controller → Service → Repository.
- Validation through `jakarta.validation` annotations.
- Global exception handlers in each service.
- Swagger enabled with Springdoc dependencies.
- CORS configured for React (`http://localhost:3000`).
- Logging enabled via Spring Boot properties.

## 3) Frontend (React + Hooks + Axios + Router + Bootstrap)

### Implemented UI modules
- Login and Registration pages.
- Protected route handling by role and token.
- Candidate dashboard, browse/search jobs, apply with resume upload.
- Employer dashboard to post jobs.
- Admin dashboard with user list and counters.

### Axios setup
- Single `api.js` client with automatic Bearer token injection.

## 4) Database Schema
- SQL file: `mysql/schema.sql`.
- Tables: `users`, `jobs`, `applications`.

## 5) Sample API Endpoint List

### Auth Service
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/admin/users` (ADMIN)
- `GET /api/admin/employers/pending` (ADMIN)
- `PATCH /api/admin/employers/{id}/approval?approved=true` (ADMIN)

### Job Service
- `POST /api/jobs` (EMPLOYER)
- `PUT /api/jobs/{id}` (EMPLOYER)
- `DELETE /api/jobs/{id}` (EMPLOYER)
- `GET /api/jobs/approved?page=0&size=10&sortBy=createdAt`
- `GET /api/jobs/search?location=...&skill=...`
- `PATCH /api/jobs/{id}/approval?approved=true` (ADMIN)

### Application Service
- `POST /api/applications/apply` (multipart: `payload` + `resume` PDF)
- `GET /api/applications/candidate/{candidateId}`
- `GET /api/applications/job/{jobId}`
- `PATCH /api/applications/{id}/status?status=SHORTLISTED`
- `GET /api/applications/{id}/resume`

## 6) Step-by-step Run Instructions

### Local without Docker
1. Create MySQL DB and run `mysql/schema.sql`.
2. Update SMTP + DB values in each `application.properties`.
3. Start services:
   - `backend/auth-service`: `mvn spring-boot:run`
   - `backend/job-service`: `mvn spring-boot:run`
   - `backend/application-service`: `mvn spring-boot:run`
   - `backend/api-gateway`: `mvn spring-boot:run`
4. Start React app:
   - `cd frontend`
   - `npm install`
   - `npm start`
5. Access:
   - Frontend: `http://localhost:3000`
   - Gateway APIs: `http://localhost:8080`

### Docker run
1. `cd docker`
2. `docker compose up --build`
3. Access services on mapped ports.

## 7) Interview Explanation Summary

- **Why microservices?** Split domain ownership (auth, jobs, applications), independent scaling/deployment, and easier team ownership.
- **JWT Flow:** login generates signed token, frontend stores token, axios adds `Authorization: Bearer ...`, backend validates token and role.
- **Security:** BCrypt password hashing, role checks, protected routes on frontend and backend.
- **File upload safety:** only PDF accepted, unique filename storage.
- **Admin governance:** employer and job approval workflows enforce moderation.
- **Scalability:** pagination/sorting on list endpoints reduces response sizes.

## API Gateway Concept (for interview)
- Gateway acts as single public endpoint for all clients.
- Handles request routing, central auth checks (can be extended), rate limiting, and observability.
- Avoids exposing each microservice directly.

## Deployment Steps (Production)
1. Containerize each service.
2. Store secrets in environment variables/secret manager.
3. Use managed MySQL (RDS/Cloud SQL).
4. Push images to registry.
5. Deploy via Kubernetes or ECS (gateway as ingress-facing service).
6. Configure CI/CD (build, test, scan, deploy).
7. Add monitoring (Prometheus/Grafana + centralized logs).
8. Use HTTPS + domain + WAF.

---

This repository provides a complete, extensible baseline ready for hardening with service discovery, centralized config, distributed tracing, and message queues.
