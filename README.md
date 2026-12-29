# Careers API

REST API backend for a job board and application submission portal.

Built with **Spring Boot 4**, **PostgreSQL**, and **Resend** for transactional email.

---

## Features

- Browse active job listings and view full job details
- Submit job applications with CV and optional cover letter (multipart upload)
- Automated emails — candidates receive a confirmation, the recruiting team receives the application with file attachments
- Admin endpoints to create, update, and delete job listings
- Swagger UI available at the root URL

---

## Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 4.0.7 (Java 21) |
| Database | PostgreSQL 16 |
| ORM | Spring Data JPA / Hibernate |
| Email | Resend API |
| Docs | SpringDoc OpenAPI (Swagger UI) |
| Build | Maven |

---

## Getting Started

### Prerequisites

- Java 21
- Maven 3.9+
- PostgreSQL (or Docker)

### Environment Variables

Create a `.env` file in the project root:

```env
DB_URL=jdbc:postgresql://localhost:5433/careers
DB_NAME=careers
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password
RESEND_API_KEY=your_resend_api_key
CAREERS_EMAIL=your_recruiting_inbox@example.com
```

### Run Locally

```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`. Open that URL in your browser to access Swagger UI.

### Run with Docker

```bash
docker compose up --build
```

This starts both PostgreSQL and the API. No local Java or database installation needed.

---

## API Endpoints

### Job Board (Public)

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/v1/public/jobs` | List all active job listings |
| `GET` | `/api/v1/public/jobs/{id}` | Get full details of a single job |

### Applications (Public)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/public/applications` | Submit a job application (multipart/form-data) |

**Application form fields:**

| Field | Type | Required |
|---|---|---|
| `jobId` | Long | Yes |
| `firstName` | String | Yes |
| `lastName` | String | Yes |
| `email` | String (email) | Yes |
| `phone` | String | Yes |
| `role` | String | Yes |
| `cv` | File (PDF) | Yes, max 1MB |
| `coverLetter` | File (PDF) | No, max 1MB |

### Job Management (Admin)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/admin/jobs` | Create a new job listing |
| `PATCH` | `/api/v1/admin/jobs/{id}` | Partially update a job listing |
| `DELETE` | `/api/v1/admin/jobs/{id}` | Delete a job listing |

---

## Project Structure

```
src/main/java/.../careers/
├── Application.java
├── common/          # BaseEntity (id, createdAt, updatedAt)
├── config/          # CORS, Resend RestClient, Swagger, root redirect
├── job/             # Job entity, service, mapper, controllers, repository
│   └── dto/
├── application/     # Application submission controller and service
│   └── dto/
├── email/           # EmailService (Resend integration)
│   └── dto/
└── exception/       # GlobalExceptionHandler, ResourceNotFoundException, ErrorResponse
```

---

## How Application Submission Works

Applications are not stored in the database. When a candidate submits:

1. The API validates the job ID exists and files are within the 1MB limit
2. A confirmation email is sent to the candidate
3. A notification email with the CV and cover letter attached is sent to the recruiting team inbox (`CAREERS_EMAIL`)

## Author

Built by [Dennis Ikechukwu](https://github.com/dennisikechukwu) · [dennislab.me](https://www.dennislab.me)
