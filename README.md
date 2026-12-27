# Hospital Appointment System

**Developed by:** Abhinav Jassi  
**Roll No.:** 24100110002

A RESTful backend application built with Spring Boot to register patients, maintain doctor details, and book or cancel hospital appointments. It demonstrates layered architecture, Spring Data JPA, validation, and centralized exception handling.

## Tech Stack
- Java 21, Spring Boot 3.5.6
- Spring Web, Spring Data JPA, Hibernate
- Bean Validation
- H2 in-memory database
- Maven

## Run
```bash
mvn spring-boot:run
```
Base URL: `http://localhost:8080`  
H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:hospitaldb` (user `sa`, blank password)

## API Endpoints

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
| GET | `/api/appointments/doctor/{doctorId}?date=2027-01-10` | Doctor's appointments on date |
| PATCH | `/api/appointments/{id}/cancel` | Cancel appointment |

## Sample Requests

Register patient:
```json
{"fullName":"Aman Sharma","email":"aman@example.com","phone":"+91 9876543210"}
```

Add doctor:
```json
{"fullName":"Dr. Meera Singh","department":"Cardiology","email":"meera@hospital.com"}
```

Book appointment (POST query parameters as above):
```json
{"appointmentDate":"2027-01-10","appointmentTime":"10:30:00","reason":"Regular check-up"}
```

## Exception Handling
- `404 Not Found`: patient, doctor, or appointment ID does not exist.
- `409 Conflict`: duplicate patient email or an already-booked doctor time slot.
- `400 Bad Request`: invalid request fields, date/time format, or invalid booking details.
- `500 Internal Server Error`: unexpected server-side failure with a safe message.

## Important
The project uses an H2 in-memory database for easy local practice. Data is reset when the application restarts. The duplicate-slot check is implemented in the service layer for learning; a production system should additionally enforce slot uniqueness transactionally at database level and add authentication, authorization, audit logging, and concurrency-safe booking.
