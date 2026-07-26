# 🚖 Taxi Booking System

A console-based Taxi Booking System developed using **Core Java** following **Layered Architecture** and **Object-Oriented Programming (OOP)** principles.

This project simulates a real-world taxi booking process by allocating the nearest available taxi based on business rules while maintaining booking history and taxi earnings.

---

## 📌 Features

- Book taxis based on pickup location and time
- Allocate the nearest available taxi
- Tie-breaker based on minimum total earnings
- Automatic fare calculation
- Maintain booking history
- Update taxi location after each trip
- Track taxi earnings
- Exception handling when no taxi is available

---

## 🏗️ Project Architecture

```
Controller
    │
    ▼
Service
    │
    ▼
Repository
    │
    ▼
Entity
```

### Layer Responsibilities

- **Controller** – Handles user interaction
- **Service** – Contains business logic
- **Repository** – Manages data storage
- **Entity** – Represents domain objects

---

## 📂 Project Structure

```
src
│# 🚖 Taxi Booking System

A console-based Taxi Booking System developed using **Core Java** following **Layered Architecture** and **Object-Oriented Programming (OOP)** principles.

This project simulates a real-world taxi booking process by allocating the nearest available taxi based on business rules while maintaining booking history and taxi earnings.

---

## 📌 Features

- Book taxis based on pickup location and time
- Allocate the nearest available taxi
- Tie-breaker based on minimum total earnings
- Automatic fare calculation
- Maintain booking history
- Update taxi location after each trip
- Track taxi earnings
- Exception handling when no taxi is available

---

## 🏗️ Project Architecture

```
Controller
    │
    ▼
Service
    │
    ▼
Repository
    │
    ▼
Entity
```

### Layer Responsibilities

- **Controller** – Handles user interaction
- **Service** – Contains business logic
- **Repository** – Manages data storage
- **Entity** – Represents domain objects

---

## 📂 Project Structure

```
src
│
├── Controller
│     └── BookingController.java
│
├── Entity
│     ├── Booking.java
│     └── Taxi.java
│
├── Service
│     ├── BookingService.java
│     └── BookingServiceImpl.java
│
├── Repository
│     ├── BookingRepository.java
│     └── BookingRepositoryImpl.java
│
└── Exception
      └── TaxiNotAvailableException.java
```

---

## 🚖 Taxi Allocation Logic

The system allocates taxis using the following priority:

1. Taxi must be free at the requested pickup time.
2. Taxi must be able to reach the pickup point.
3. Select the nearest taxi.
4. If multiple taxis are equally near, choose the taxi with the **least total earnings**.

This approach ensures fair ride distribution while minimizing customer waiting time.

---

## 💰 Fare Calculation

```
Base Fare = 100

Distance = Number of points × 15 km

Fare = 100 + ((Distance - 5) × 10)
```

---

## 🛠️ Technologies Used

- Core Java
- Object-Oriented Programming
- Collections Framework
- Exception Handling
- Layered Architecture
- IntelliJ IDEA

---

## 🎯 OOP Concepts Applied

- Encapsulation
- Abstraction
- Polymorphism (Interfaces)
- Inheritance
- Constructor Overloading

---

## 💡 Future Enhancements

- MySQL Database Integration
- JDBC / Spring Data JPA
- Spring Boot REST APIs
- Driver Authentication
- Customer Authentication
- Logging
- Unit Testing (JUnit)
- Thread-safe Concurrent Booking
- Dynamic Fare Calculation
- Real-time Taxi Tracking

---

## ▶️ How to Run

1. Clone the repository

```
git clone https://github.com/<your-username>/taxi-booking-system-java.git
```

2. Open the project in IntelliJ IDEA.

3. Run

```
BookingController.java
```

4. Enter

- Pickup Point
- Drop Point
- Pickup Time

The system automatically allocates the best available taxi.

---

## 📸 Sample Output

```
Enter Pickup Point : A
Enter Drop Point   : D
Enter Pickup Time  : 9

Taxi 1 is allocated!

Booking Successful

Taxi ID : 1
Pickup  : A
Drop    : D
Fare    : 550
```

---

## 📚 Learning Outcomes

This project helped strengthen my understanding of:

- Object-Oriented Design
- Layered Architecture
- Business Logic Implementation
- Java Collections
- Exception Handling
- Clean Code Practices
- Separation of Concerns
- Problem Solving

---

## 👨‍💻 Author

**Mohammed Hussain F**

- LinkedIn
- GitHub
- LeetCode

---

⭐ If you found this project useful, feel free to star the repository.
├── Controller
│     └── BookingController.java
│
├── Entity
│     ├── Booking.java
│     └── Taxi.java
│
├── Service
│     ├── BookingService.java
│     └── BookingServiceImpl.java
│
├── Repository
│     ├── BookingRepository.java
│     └── BookingRepositoryImpl.java
│
└── Exception
      └── TaxiNotAvailableException.java
```

---

## 🚖 Taxi Allocation Logic

The system allocates taxis using the following priority:

1. Taxi must be free at the requested pickup time.
2. Taxi must be able to reach the pickup point.
3. Select the nearest taxi.
4. If multiple taxis are equally near, choose the taxi with the **least total earnings**.

This approach ensures fair ride distribution while minimizing customer waiting time.

---

## 💰 Fare Calculation

```
Base Fare = 100

Distance = Number of points × 15 km

Fare = 100 + ((Distance - 5) × 10)
```

---

## 🛠️ Technologies Used

- Core Java
- Object-Oriented Programming
- Collections Framework
- Exception Handling
- Layered Architecture
- IntelliJ IDEA

---

## 🎯 OOP Concepts Applied

- Encapsulation
- Abstraction
- Polymorphism (Interfaces)
- Inheritance
- Constructor Overloading

---

## 💡 Future Enhancements

- MySQL Database Integration
- JDBC / Spring Data JPA
- Spring Boot REST APIs
- Driver Authentication
- Customer Authentication
- Logging
- Unit Testing (JUnit)
- Thread-safe Concurrent Booking
- Dynamic Fare Calculation
- Real-time Taxi Tracking

---

## ▶️ How to Run

1. Clone the repository

```
git clone https://github.com/<your-username>/taxi-booking-system-java.git
```

2. Open the project in IntelliJ IDEA.

3. Run

```
BookingController.java
```

4. Enter

- Pickup Point
- Drop Point
- Pickup Time

The system automatically allocates the best available taxi.

---

## 📸 Sample Output

```
Enter Pickup Point : A
Enter Drop Point   : D
Enter Pickup Time  : 9

Taxi 1 is allocated!

Booking Successful

Taxi ID : 1
Pickup  : A
Drop    : D
Fare    : 550
```

---

## 📚 Learning Outcomes

This project helped strengthen my understanding of:

- Object-Oriented Design
- Layered Architecture
- Business Logic Implementation
- Java Collections
- Exception Handling
- Clean Code Practices
- Separation of Concerns
- Problem Solving

---

## 👨‍💻 Author

**Mohammed Hussain F**

- LinkedIn
- GitHub
- LeetCode

---

⭐ If you found this project useful, feel free to star the repository.
