Job Board Backend

Overview
--------
This repository contains a Spring Boot backend that implements a minimal job board platform. Key features:

- Data models for employers, candidates, job listings, resumes, and applications
- REST API for posting and searching jobs, uploading and downloading resumes, and basic admin reporting
- Spring Data JPA persistence with H2 in-memory database for development and testing

Prerequisites
-------------
- Java 17 (JDK)
- Maven (the project includes the Maven wrapper `mvnw`)

Running locally
-----------------
From the `backend` directory run:

```powershell
./mvnw spring-boot:run
```

The application starts on port 8080 by default.

H2 Console
----------
The H2 console is available at:

http://localhost:8080/h2-console

Use JDBC URL: `jdbc:h2:mem:jobdb`, User: `sa`, Password: (empty)

API Endpoints
-------------
- POST /api/jobs — Create a job listing. Expects JSON `JobListing` payload.
- GET /api/jobs — List and search job listings. Supports query parameters `title` and `location`.
- GET /api/jobs/{id} — Get job details by id.
- POST /api/resumes — Upload a resume. Multipart form data: `file`, `name`, `email`.
- GET /api/resumes/{id} — Download a previously uploaded resume.
- GET /api/admin/stats — Basic counts for jobs, applications, candidates, and employers.

Notes and Recommendations
-------------------------
- The project uses an in-memory H2 database by default and is configured for development convenience.
- Security is relaxed to simplify local testing; do not use this configuration in production.
- For production deployments:
	- Replace H2 with a managed relational database (MySQL, Postgres, etc.) and secure credentials via environment variables or a secrets manager.
	- Enable authentication and authorization.
	- Add input validation, file size limits, virus scanning for uploads, and rate limiting.

Repository layout
-----------------
- `src/main/java` — application source
- `src/main/resources/application.properties` — configuration
- `pom.xml` — Maven build file

Support
-------
If you need help running the project or want additional features (pagination, filtering, user accounts, web UI), open an issue or request changes.

