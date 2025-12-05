# Golf Club API

This project is a Spring Boot REST API for managing golf club members and tournaments.  
The application runs inside Docker using Docker Compose and uses MySQL as the database.

---

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL 8
- Docker & Docker Compose

---

## How to Run the Project

### 1. Start Docker
Make sure Docker Desktop is running.

### 2. Build and run containers
Inside the project folder, run:
docker compose up –build
This will:
- Start a MySQL database container
- Build and start the Spring Boot application container
- Create required tables automatically using JPA

The API will be available at:http://localhost:8081
(MySQL is exposed on port 3307)

---

## API Endpoints

### Members API
| Method | Endpoint                | Description                |
|--------|---------------------------|-----------------------------|
| GET    | `/members`               | Get all members            |
| GET    | `/members/{id}`          | Get member by ID           |
| POST   | `/members`               | Add new member             |
| PUT    | `/members/{id}`          | Update member              |
| DELETE | `/members/{id}`          | Delete member              |
| GET    | `/members/search/name`   | Search members by name     |
| GET    | `/members/search/phone`  | Search members by phone    |

#### Example Member JSON
{
“name”: “Ramadan”,
“email”: “ramadan@test.com”,
“phone”: “7090000000”,
“address”: “St. John’s”,
“membershipStartDate”: “2024-01-01”,
“membershipDuration”: 12
}
---

### Tournaments API
| Method | Endpoint                       | Description                     |
|--------|--------------------------------|---------------------------------|
| GET    | `/tournaments`                 | Get all tournaments             |
| GET    | `/tournaments/{id}`            | Get tournament by ID            |
| POST   | `/tournaments`                 | Add new tournament              |
| PUT    | `/tournaments/{id}`            | Update tournament               |
| DELETE | `/tournaments/{id}`            | Delete tournament               |
| GET    | `/tournaments/search/location` | Search tournaments by location  |
| GET    | `/tournaments/search/start-date` | Search by start date          |
| GET    | `/tournaments/{id}/members`    | Get members in a tournament     |

#### Example Tournament JSON
{
“location”: “St. John’s”,
“startDate”: “2024-05-01”,
“endDate”: “2024-05-03”,
“entryFee”: 50.0,
“cashPrize”: 500.0
}
---

## Docker Information

### Application Container
- Runs Spring Boot on port **8080** inside container
- Exposed as **8081** outside

### MySQL Container
- Runs MySQL 8
- Database name: `golf_db`
- Username: `root`
- Password: `root`
- Exposed as port **3307**

---

## Stop Containers
To stop the project:
docker compose down

---

## Project Structure
src/main/java/com/ramadan/golf
├── controller
├── model
├── repository
├── service
└── GolfClubApiApplication.java

---

## Notes
- All tables are created automatically using JPA.
- API responses are returned as JSON.
- Endpoints were tested using Postman.