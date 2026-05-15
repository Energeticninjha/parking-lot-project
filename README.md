# Parking Lot Management System - Production Ready

The Parking Lot Management System is a robust Java application designed with a strong focus on Object-Oriented Programming (OOP) principles and design patterns. This project serves as a perfect demonstration for senior-level software engineering interviews.

## 🚀 How to Run the Project

### Prerequisites
- **Java 17** or higher installed.
- **Maven** installed.

### Steps to Run
1. **Navigate to the Project Directory**:
   Open your terminal/command prompt and navigate to the project root:
   ```bash
   cd "e:\parking lot system project"
   ```

2. **Compile the Project**:
   ```bash
   mvn clean compile
   ```

3. **Run the Application**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.parkinglot.Main"
   ```

---

## 🏗️ Key OOP Concepts Used

This project was built to showcase deep understanding of software design. Here is how the core concepts are applied:

### 1. Abstraction
- **Definition**: Hiding internal implementation and showing only functionality.
- **Implementation**: The `Vehicle` and `ParkingSpot` classes are `abstract`. They define common properties but cannot be instantiated directly.

### 2. Encapsulation
- **Definition**: Binding data and code together and restricting access to data.
- **Implementation**: All fields in our model classes are `private`. We provide controlled access through public `getters`.

### 3. Inheritance
- **Definition**: Creating new classes from existing ones to reuse properties and behaviors.
- **Implementation**: `Motorcycle`, `Car`, and `Truck` inherit from `Vehicle`. Various spot types inherit from `ParkingSpot`.

### 4. Polymorphism
- **Definition**: The ability of an object to take many forms.
- **Implementation**: `FareStrategy` implementations provide their own logic for `calculateFare`. `ParkingService` handles any `Vehicle` type at runtime.

### 5. SOLID Principles
- **S (Single Responsibility)**: `ParkingService` handles business logic; `FareStrategy` handles pricing.
- **O (Open/Closed)**: Add new strategies without changing existing service logic.
- **L (Liskov Substitution)**: Any subclass of `Vehicle` works where a `Vehicle` is expected.
- **I (Interface Segregation)**: Small, focused interfaces like `ParkingObserver`.
- **D (Dependency Inversion)**: `ParkingService` depends on `FareStrategy` interface.

---

## 🎨 Design Patterns Included

| Pattern | Implementation | Purpose |
| :--- | :--- | :--- |
| **Singleton** | `ParkingLot` | Thread-safe double-checked locking for single instance. |
| **Factory** | `VehicleFactory` | Encapsulates instantiation logic. |
| **Strategy** | `FareStrategy` | Switch pricing algorithms at runtime. |
| **Observer** | `ParkingObserver` | Decouples UI/Status boards from core logic. |

---

## 💡 Suggestions for Improvements

1. **Persistence Layer**: Integrate a database (like H2 or PostgreSQL).
2. **REST API**: Use Spring Boot to expose RESTful endpoints.
3. **Concurrency Handling**: Use `ReadWriteLock` for thread safety under high load.
4. **Advanced Spot Search**: Implement nearest-spot logic using distance metrics.
