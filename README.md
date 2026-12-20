# MovieShark - Movie Ticket Booking System

## 📋 Project Overview

MovieShark is a **Spring Boot-based RESTful API** for a movie ticket booking application. It provides a complete backend solution for managing movies, theaters, shows, users, and ticket bookings with real-time seat management and Kafka-based notification system.

---

## 🎯 Key Features

### ✅ Core Functionality
- **User Management** - Registration with encrypted passwords (BCrypt)
- **Movie Management** - Add and retrieve movies with genres
- **Theater Management** - Theater setup with pre-configured seats (REGULAR + RECLINER)
- **Show Management** - Schedule shows with automatic seat instance generation
- **Ticket Booking** - Checks seat availability and calculates the booking amount; concurrent booking safety is not guaranteed by the current implementation
- **Reviews** - Users can add and retrieve movie reviews with ratings
- **Search & Filter** - Case-insensitive search for shows by city, movie, and theater

### 🔒 Security
- **Password Encryption** - BCrypt password encoder for secure storage
- **Stateless request handling** - The current security filter chain permits all requests; JWT authentication and role-based authorization are not implemented
- **Password Hashing** - BCrypt is used when registering users
- **Security follow-up** - Review signup role assignment and user response fields before production; current user resources may expose the stored password hash

### 🔄 Integrations
- **Kafka Messaging** - Asynchronous notification system for ticket bookings
- **Email Notifications** - Kafka consumer attempts booking email notifications; delivery depends on runtime mail configuration
- **SMS Notifications** - Current implementation logs an SMS notification rather than sending one
- **Transactions** - Show creation is transactional; ticket booking currently has no `@Transactional` boundary

### 📊 Error Handling
- **Global Exception Handler** - Centralized error handling with clean JSON responses
- **Custom Exceptions** - NotFoundException for business logic errors
- **HTTP Status Codes** - Proper status codes (200, 201, 404, 500)

---

## 🏗️ Architecture

### Technology Stack
```
Backend:        Spring Boot 3.1.2
Framework:      Spring Security 6.1.2, Spring Data JPA
Database:       MySQL 8.0.33, Hibernate 6.2.6
Build Tool:     Maven
Java Version:   17.0.2
Message Queue:  Apache Kafka
JSON:           Jackson 2.x
```

### Layered Architecture
```
┌──────────────────────────────┐
│ REST Client                  │
│ (frontend, Postman, etc.)    │
└──────────────┬───────────────┘
               │ HTTP request / response
               ▼
┌──────────────────────────────┐
│ Spring Security Filter Chain │
│ Stateless; permits all       │
│ all incoming requests       │
└──────────────┬───────────────┘
               ▼
┌──────────────────────────────┐
│ REST Controller Layer        │
│ User, Movie, Theater, Show,  │
│ Ticket, Review controllers   │
└──────────────┬───────────────┘
               │ delegates feature operations
               ▼
┌──────────────────────────────┐
│ Service Layer                │
│ Business logic and mapping   │
│ resource/entity conversion   │
└──────────────┬───────────────┘
               │ repository calls
               ▼
┌──────────────────────────────┐
│ Spring Data JPA Repositories │
└──────────────┬───────────────┘
               │ JPA operations
               ▼
┌──────────────────────────────┐
│ Hibernate ORM                │
│ Maps JPA entities to tables  │
└──────────────┬───────────────┘
               │ SQL
               ▼
┌──────────────────────────────┐
│ MySQL Database               │
└──────────────────────────────┘

API request/response models: resource DTOs are used at the controller/service boundary.
Persistence models: domain entities are mapped by JPA/Hibernate; they are not a separate
request-processing layer between repositories and the database.

TICKET BOOKING NOTIFICATION FLOW
┌─────────────────┐  booking event   ┌─────────────────┐
│ TicketService   │─────────────────▶│ Kafka topic     │
│ saves ticket,   │                  │ TICKET_BOOKED   │
│ then publishes  │                  └────────┬────────┘
└─────────────────┘                           │ consumed by
                                              ▼
                                   ┌─────────────────────┐
                                   │ NotificationConsumer│
                                   └──────────┬──────────┘
                                              ▼
                                   ┌─────────────────────┐
                                   │ NotificationService │
                                   └──────────┬──────────┘
                                    ┌─────────┴──────────┐
                                    ▼                    ▼
                          ┌────────────────┐   ┌──────────────────┐
                          │ Email via SMTP │   │ SMS: log only    │
                          │ (config needed)│   │ no SMS provider  │
                          └────────────────┘   └──────────────────┘
```

### Main request flows

1. **Standard API request:** A REST client sends an HTTP request through the stateless Spring Security filter chain to a controller. The current filter chain permits all requests; it does not authenticate users or enforce roles.
2. **Business and persistence flow:** Controllers use resource DTOs for API data and delegate to services. Services perform feature logic and call Spring Data JPA repositories. Hibernate maps domain entities to MySQL tables; entities are persistence models, not a separate layer after repositories.
3. **Show creation:** `ShowService` loads the referenced movie and theater, creates the show, and creates per-show seat instances from the theater's seat blueprint. This operation is transactional.
4. **Ticket booking and notifications:** `TicketService` checks requested seats, marks them booked, calculates the amount, and saves the ticket. It then attempts to publish a booking event to Kafka; `NotificationConsumer` passes the event to `NotificationService`. Email delivery depends on runtime SMTP configuration, while SMS currently only logs a message. The booking operation itself is not annotated `@Transactional` and has no explicit seat lock.

---

## 📦 Project Structure

```
movieshark/
├── src/main/java/
│   ├── com/gfg/movieshark/
│   │   └── MoviesharkApplication.java (Main Entry Point)
│   ├── config/
│   │   ├── SecurityConfiguration.java (Security config with BCrypt)
│   │   ├── GlobalExceptionHandler.java (Global error handling)
│   │   ├── KafkaConfig.java (Kafka producer/consumer setup)
│   │   ├── MailConfiguration.java (Email service config)
│   │   └── MyAuthorityProvider.java (Custom auth provider)
│   ├── controller/
│   │   ├── UserController.java (User endpoints)
│   │   ├── MovieController.java (Movie endpoints)
│   │   ├── TheaterController.java (Theater endpoints)
│   │   ├── ShowController.java (Show endpoints)
│   │   ├── TicketController.java (Ticket booking endpoints)
│   │   └── ReviewController.java (Review endpoints)
│   ├── service/
│   │   ├── UserService.java (User business logic)
│   │   ├── MovieService.java (Movie business logic)
│   │   ├── TicketService.java (Ticket booking + Kafka)
│   │   ├── ReviewService.java (Review management)
│   │   ├── TheaterService.java (Theater management)
│   │   ├── ShowService.java (Show + seat management)
│   │   ├── NotificationService.java (Email/SMS)
│   │   └── UserAuthService.java (Authentication)
│   ├── repository/
│   │   ├── UserRepository.java (JPA Repository)
│   │   ├── TicketRepository.java
│   │   ├── ShowRepository.java (Custom SQL queries)
│   │   └── (Other repositories...)
│   ├── domain/
│   │   ├── User.java (JPA Entity with UserDetails)
│   │   ├── Movie.java (Movie entity)
│   │   ├── Ticket.java (Ticket entity + mapper)
│   │   ├── Show.java (Show entity + timestamps)
│   │   ├── Theater.java (Theater entity)
│   │   ├── ShowSeat.java (Seat instance per show)
│   │   └── Review.java (Review entity)
│   ├── resource/
│   │   ├── UserResource.java (DTO with encrypted password)
│   │   ├── TicketResource.java (DTO with LocalDateTime)
│   │   ├── ShowResource.java (DTO with timestamps)
│   │   └── (Other DTOs...)
│   ├── exception/
│   │   └── NotFoundException.java (Custom exception)
│   ├── enums/
│   │   ├── Role.java (USER, ADMIN)
│   │   ├── Genre.java (Movie genres)
│   │   └── SeatType.java (REGULAR, RECLINER)
│   └── consumer/
│       └── NotificationConsumer.java (Kafka listener)
├── pom.xml (Dependencies & build config)
└── README.md (This file)
```

---

## 🚀 API Endpoints (13 Total)

### 1. USER ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/user/signup` | Register new user (password encrypted with BCrypt) |
| GET | `/user/{id}` | Get user details |

### 2. MOVIE ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/movie/add` | Add new movie |
| GET | `/movie/{id}` | Get movie by ID |
| GET | `/movie/title?title=X` | Get movie by title (case-insensitive) |

### 3. THEATER ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/theater/add` | Add theater with pre-configured seats |
| GET | `/theater/{id}` | Get theater details |

### 4. SHOW ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/show/add` | Create show (auto-generates seat instances) |
| GET | `/show/search?city=X&movieName=Y&theaterName=Z` | Search shows (case-insensitive, LOWER() SQL) |

### 5. TICKET ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/ticket/book` | Book ticket with real-time seat availability |
| GET | `/ticket/{id}` | Get ticket with show details |

### 6. REVIEW ENDPOINTS
| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | `/review/add` | Add movie review |
| GET | `/review/find?reviewId=X` | Get review by ID |

---

## 💡 Key Technical Implementation Details

### 1. **Database Design**
- **MySQL 8.0.33** with Hibernate 6.2.6
- **Entity Relationships:**
   - Theater has many Shows (1:N)
  - Show has many ShowSeats & Tickets (1:N)
  - Theater has many TheaterSeats (pre-configured blueprint)
  - User has many Tickets (1:N)
   - Movie has many Shows & Reviews (1:N)

### 2. **Temporal Type Handling**
```java
// Hibernate 6 Compatible Timestamps
@CreationTimestamp
@Column(name="created_at")
private LocalDateTime createdAt;

@UpdateTimestamp
@Column(name="updated_at")
private LocalDateTime updatedAt;

// JSON Serialization with Jackson
@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss")
@JsonSerialize(using=LocalDateTimeSerializer.class)
@JsonDeserialize(using=LocalDateTimeDeserializer.class)
private LocalDateTime bookedAt;
```

### 3. **Password Encryption (BCrypt)**
```java
// SecurityConfiguration.java
@Bean
public PasswordEncoder getMyPasswordEncoder() {
    return new BCryptPasswordEncoder();
}

// UserService.java
user.setPassword(passwordEncoder.encode(user.getPassword()));
```

### 4. **Real-time Seat Management**
```java
// Show Creation automatically generates ShowSeat instances
// Each show has independent seat availability
// Seats are marked as "booked" during ticket booking
// New shows don't affect previously booked seats
```

### 5. **Global Exception Handler**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    @ExceptionHandler(NotFoundException.class)
    // Returns clean JSON error responses with HTTP status codes
}
```

### 6. **Kafka Integration**
```java
// TicketService attempts to publish a booking event to Kafka
// NotificationConsumer handles the event and calls NotificationService
// Kafka send errors are caught/logged; notification delivery depends on configuration
```

### 7. **Custom SQL Queries with LOWER()**
```java
// Case-insensitive search
@Query(value = "select s.* from shows s, movies m where 
    LOWER(m.title)=LOWER(?) ...", nativeQuery = true)
```

---

## 🔐 Security Features Implemented

1. **BCrypt Password Encryption**
   - One-way hashing with salt
   - Different hash for same password (due to salt)
   - Industry standard security

2. **Current API access configuration**
   - Session management is stateless
   - The filter chain currently permits all requests
   - JWT authentication and role-based authorization are not implemented

3. **Transaction Management**
   - Show creation uses `@Transactional`
   - Ticket booking has no `@Transactional` boundary or explicit seat lock
   - Concurrent requests may therefore race when booking the same seat

4. **Input Validation**
   - Some resource DTOs declare Jakarta validation constraints
   - Controllers do not consistently trigger DTO validation with `@Valid`; do not assume all constraints run

5. **Error Handling**
   - No stack traces exposed to client
   - Clean error messages
   - Proper HTTP status codes

---

## 📊 Database Schema Highlights

### Key Tables
```
users (id, name, password_encrypted, mobile, email, role)
movies (id, title, genre, rating)
theaters (id, name, city, address)
theater_seats (id, theater_id, seat_number, seat_type) [Blueprint]
shows (id, show_time, movie_id, theater_id, created_at, updated_at)
show_seats (id, show_id, seat_number, seat_type, is_booked, booked_at) [Instance]
tickets (id, user_id, show_id, allotted_seats, amount, booked_at)
review_table (id, movie_id, movie_review, rating)
```

### Important Relationships
- **Theater → TheaterSeats** (Blueprint)
- **Show → ShowSeats** (Instance per show - independent)
- **Ticket → ShowSeats** (A ticket can reference multiple show seats)
- **User → Tickets** (Booking history)

---

## 🧪 Testing Instructions

### Prerequisites
- MySQL 8.0.33 running
- Kafka running (for notifications)
- Java 17 JDK
- Postman or similar REST client

### Build & Run
```bash
# Build project
mvn clean install -DskipTests

# Run application
mvn spring-boot:run

# Application will start on http://localhost:8082
```

### Test Workflow
1. **Add Movie** → Get movieId
2. **Add Theater** → Get theaterId (comes with 10 seats)
3. **Add Show** → Get showId (creates seat instances)
4. **Add User** → Get userId
5. **Book Ticket** → Verify seats marked as booked
6. **Search Shows** → Test case-insensitive filtering
7. **Add Review** → Calculate average rating
8. **Get Endpoints** → Verify all resources

---


### Advanced Features
- ✅ **Seat Management** - Per-show seat instances and availability checks (concurrent booking protection is a known gap)
- ✅ **Kafka Integration** - Booking events are published for notification processing
- ✅ **Entity Relationships** - JPA relationships across users, tickets, shows, movies, and theaters
- ✅ **Custom SQL Queries** - Native queries support case-insensitive show search
- ✅ **Temporal Type Handling** - Hibernate 6 LocalDateTime mapping

### Security Implementation
- ✅ **BCrypt Encryption** - Industry-standard password hashing
- ✅ **Spring Security 6.x** - Stateless filter-chain configuration
- ⚠️ **Authentication/authorization** - Current filter chain permits all requests; JWT and role enforcement are not implemented
- ⚠️ **Input Validation** - DTO constraints exist but are not consistently activated by controllers

### Database Optimization
- ✅ **Transaction Management** - Show creation uses `@Transactional`; ticket booking currently does not
- ✅ **Case-insensitive Search** - LOWER() SQL function
- **Seat pricing** - Current show creation assigns the same rate (100) to every generated seat, regardless of seat type

### Problem-Solving Demonstrated
- ✅ Fixed Hibernate 6 temporal type compatibility (java.sql.Date → LocalDateTime)
- ✅ Resolved Jackson LocalDateTime serialization issues
- ✅ Added centralized exception handling for supported exception types
- ✅ Fixed SQL alias duplication in native queries
- ✅ Encoded user passwords with BCrypt during signup
- ⚠️ Concurrent seat booking still needs transaction/locking protection

---

## 📈 Scalability Considerations

1. **Horizontal Scaling**
   - Stateless request handling is a useful starting point, but authentication is not implemented
   - Database connection pooling (HikariCP)
   - Kafka separates notification processing from the HTTP request path

2. **Performance Optimization**
   - Native SQL queries for complex joins
   - Evaluate indexes and transaction isolation based on measured query and booking workloads

3. **Future Enhancements**
   - JWT token-based authentication
   - Redis caching for seat availability
   - Microservices decomposition
   - API rate limiting & throttling

---

## 📝 API Response Examples

### Successful Booking
```json
{
  "id": 1,
  "allottedSeats": "1A 1B",
  "amount": 200.0,
  "bookedAt": "2026-01-16T00:50:16",
  "show": {
    "id": 1,
    "showTime": "2026-01-20T14:30:00",
    "movieId": 1,
    "theaterId": 1
  }
}
```

### Error Response
```json
{
  "status": 404,
  "message": "Seats Not Available for Booking"
}
```

---

## 🔧 Configuration Files

### application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/movieshark
spring.datasource.username=root
spring.datasource.password=Raju@1234
spring.jpa.hibernate.ddl-auto=update
server.port=8082
```

### pom.xml Dependencies
- Spring Boot Starter Web (REST APIs)
- Spring Boot Starter Data JPA (ORM)
- Spring Security (Authentication & Authorization)
- MySQL Connector (Database)
- Kafka (Message Queue)
- Lombok (Boilerplate reduction)
- Jackson (JSON serialization)

---


