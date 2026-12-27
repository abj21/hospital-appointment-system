# Hospital Appointment System

**Developer:** Abhinav Jassi  
**Roll No.:** 24100110002

A RESTful backend application built with Spring Boot to register patients, maintain doctor details, and book or cancel hospital appointments. It demonstrates layered architecture, Spring Data JPA, validation, and centralized exception handling.

## Tech stack
- Java 21, Spring Boot 3.5.6
- Spring Web, Spring Data JPA, Hibernate
- Bean Validation
- H2 in-memory database
- Maven

## Run locally
Prerequisites: JDK 21 and Maven.

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080`  
H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:hospitaldb` (user `sa`, blank password)

## API endpoints

### Patients
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/patients` | Register patient |
| GET | `/api/patients` | List patients |
| GET | `/api/patients/{id}` | Find patient |

### Doctors
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/doctors` | Add doctor |
| GET | `/api/doctors` | List doctors |
| GET | `/api/doctors/{id}` | Find doctor |

### Appointments
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/appointments/book?patientId=1&doctorId=1` | Book appointment |
| GET | `/api/appointments` | List appointments |
| GET | `/api/appointments/{id}` | Find appointment |
| GET | `/api/appointments/patient/{patientId}` | Patient's appointments |
| GET | `/api/appointments/doctor/{doctorId}?date=2027-01-10` | Doctor appointments on date |
| PATCH | `/api/appointments/{id}/cancel` | Cancel appointment |

## Sample requests

Register a patient:
```json
{"fullName":"Aman Sharma","email":"aman@example.com","phone":"+91 9876543210"}
```

Add a doctor:
```json
{"fullName":"Dr. Meera Singh","department":"Cardiology","email":"meera@hospital.com"}
```

Book an appointment (use the query parameters above):
```json
{"appointmentDate":"2027-01-10","appointmentTime":"10:30:00","reason":"Regular check-up"}
```

## Testing
The API testing document contains 20 pages of Postman test screenshots and response evidence. It covers successful patient/doctor retrieval, appointment creation/listing/cancellation, invalid IDs, and booking validation cases.

## Known observations
The supplied testing evidence records an invalid-doctor booking returning HTTP 500 on page 15. The current service layer explicitly checks patient and doctor IDs and throws a not-found exception; verify this behavior after a local build/run.

## Limitations and future improvements
This project uses an H2 in-memory database, so data resets when the application restarts. The duplicate-slot check is performed in the service layer for learning purposes. A production implementation should enforce slot uniqueness transactionally at database level and add authentication, authorization, audit logging, and concurrency-safe booking.
