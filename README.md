# Loans Microservice

## Overview
The **Loans Microservice** is a Spring Boot-based service that manages loan-related operations, including loan creation, retrieval, and validation. It is designed with RESTful APIs and follows microservices best practices.

## Features
- **Loan Management**: Create and retrieve loan details.
- **Validation**: Ensures correct loan type and input format.
- **Global Exception Handling**: Handles API errors effectively.
- **OpenAPI Documentation**: Integrated Swagger for API documentation.
- **Database Integration**: Uses JPA with MySQL.
- **Auditing**: Implements auditing with `AuditorAware`.

## Technologies Used
- Java 21
- Spring Boot 3
- Spring Data JPA
- Hibernate
- MySQL
- Spring Security
- Swagger (springdoc-openapi)
- Lombok
- Docker
- Kafka (for future integration)

## Installation & Setup
### Prerequisites
- JDK 21
- MySQL Database
- Docker (optional, for containerized deployment)

### Clone the Repository
```sh
git clone https://github.com/yourusername/loans-svc.git
cd loans-svc
```

### Configure Database
Update `application.properties` or `application.yml` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/loans_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### Build & Run
#### Using Maven
```sh
mvn clean install
mvn spring-boot:run
```

#### Using Docker
```sh
docker build -t loans-svc .
docker run -p 8080:8080 loans-svc
```

## API Endpoints
| Method | Endpoint                | Description               |
|--------|-------------------------|---------------------------|
| POST   | `/api/loans`            | Create a new loan        |
| GET    | `/api/loans/{id}`       | Get loan details by ID   |
| GET    | `/api/loans/mobile/{mobileNumber}` | Get loan by mobile number |

### OpenAPI Documentation
Once the application is running, visit:
```
http://localhost:8080/swagger-ui/index.html
```

## Exception Handling
- `ResourceNotFoundException` → 404 Not Found
- `LoanAlreadyExistsException` → 409 Conflict
- `MethodArgumentNotValidException` → 400 Bad Request
- `Exception` → 500 Internal Server Error

## Contributing
Feel free to fork the repository and submit pull requests.

## Contact
Developed by **Bavigadda Prudhviraj**
- Email: [prudhviraj729@gmail.com](mailto:prudhviraj729@gmail.com)
- LinkedIn: [Profile](https://www.linkedin.com/in/bavigadda-prudhviraj-822568210/)
- GitHub: [Bavigadda-Prudhviraj](https://github.com/Bavigadda-Prudhviraj)

## License
Licensed under [Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0).

