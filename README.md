# Hospital Appointment System

A RESTful backend application built with **Java 21** and **Spring Boot 3.5.6** for patient registration, doctor records, and hospital appointment management.

**Developer:** Abhinav Jassi  
**Roll Number:** 24100110002

## Features
- Patient registration and retrieval
- Doctor listing and retrieval
- Appointment booking, listing, filtering, and cancellation
- Request validation and centralized exception handling

## Tech Stack
Java 21 · Spring Boot 3.5.6 · Spring Web · Spring Data JPA/Hibernate · Jakarta Validation · H2 · Maven

## Run locally
Prerequisites: JDK 21 and Maven.

```bash
mvn spring-boot:run
```

The app starts at `http://localhost:8080`.

H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:hospitaldb`  
Username: `sa` · Password: blank

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/patients` | Register patient |
| GET | `/api/patients` | List patients |
| GET | `/api/patients/{id}` | Get patient |
| GET | `/api/doctors` | List doctors |
| GET | `/api/doctors/{id}` | Get doctor |
| POST | `/api/appointments/book?patientId=1&doctorId=1` | Book appointment |
| GET | `/api/appointments` | List appointments |
| GET | `/api/appointments/{id}` | Get appointment |
| GET | `/api/appointments/patient/{patientId}` | Patient appointments |
| GET | `/api/appointments/doctor/{doctorId}?date=2027-01-10` | Doctor appointments by date |
| PATCH | `/api/appointments/{id}/cancel` | Cancel appointment |

## Testing evidence
See [`docs/api-testing-evidence.pdf`](docs/api-testing-evidence.pdf) and [`docs/TESTING-SUMMARY.md`](docs/TESTING-SUMMARY.md) for the supplied 20-page API test evidence. It includes successful requests and negative cases. One observed issue: booking with an invalid doctor ID returned `500 Internal Server Error` (evidence page 15); this should be reviewed.

## Limitations and future improvements
This is an educational backend project, not a production-ready hospital system. Consider adding authentication/authorization, persistent database configuration, database-enforced slot uniqueness, audit logging, automated integration tests, and stronger patient-data protections.

No license is included; contact the author before reuse or redistribution.
