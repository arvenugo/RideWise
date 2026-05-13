# SOLID Reflection

## Introduction

This project was designed using SOLID principles to improve
maintainability, scalability, flexibility, and code readability.

The application follows layered architecture with:
- Entity classes
- Service classes
- Strategy interfaces
- Strategy implementations
- Main UI layer

This separation helped reduce tight coupling and improve extensibility.

---

# 1. Single Responsibility Principle (SRP)

## Definition

A class should have only one reason to change.

---

## How It Was Applied

### Entity Classes

Classes like:
- Driver
- Rider
- Ride
- FareReceipt

only store data and represent domain objects.

Example:
```java
Driver
```

responsibility:
- maintain driver information only

---

### Service Classes

Each service handles one business domain.

| Service | Responsibility |
|---|---|
| DriverService | Manage drivers |
| RiderService | Manage riders |
| RideService | Manage rides |

Example:
```java
DriverService
```

only:
- registers drivers
- updates availability
- lists drivers

It does NOT:
- calculate fares
- manage riders
- handle UI input

---


## Benefit

- easier debugging
- better readability
- isolated changes
- simpler testing

---

# 2. Open Closed Principle (OCP)

## Definition

Software entities should be:
- open for extension
- closed for modification

---

## How It Was Applied

### Fare Strategy

The project uses:
```java
FareStrategy
```

Different implementations can be added:
- NormalFareStrategy
- PremiumFareStrategy
- SurgeFareStrategy

without modifying:
```java
RideService
```

Example:
```java
public class PremiumFareStrategy
        implements FareStrategy
```

---

### Ride Matching Strategy

The application also uses:
```java
RideMatchingStrategy
```

New matching algorithms can be introduced:
- NearestDriverStrategy
- HighestRatedDriverStrategy

without changing existing service logic.

---

## Benefit

- easy feature addition
- reduced regression risk
- scalable architecture

---

# 3. Liskov Substitution Principle (LSP)

## Definition

Objects of subclasses should be replaceable
with objects of their parent type.

---

## How It Was Applied

All strategy implementations correctly substitute
their interfaces.

Example:
```java
FareStrategy strategy =
        new NormalFareStrategy();
```

can later become:
```java
FareStrategy strategy =
        new PremiumFareStrategy();
```

without affecting system behavior.

The same applies to:
```java
RideMatchingStrategy
```

---

## Benefit

- runtime flexibility
- proper polymorphism
- interchangeable implementations

---

# 4. Interface Segregation Principle (ISP)

## Definition

Clients should not be forced to depend
on methods they do not use.

---

## How It Was Applied

The project uses focused interfaces.

Example:
```java
FareStrategy
```

contains only:
```java
calculateFare()
```

Similarly:
```java
RideMatchingStrategy
```

contains only:
```java
matchDriver()
```

Interfaces are small and purpose-specific.

---

## Benefit

- cleaner contracts
- lower coupling
- easier implementation

---

# 5. Dependency Inversion Principle (DIP)

## Definition

High-level modules should depend on abstractions,
not concrete implementations.

---

## How It Was Applied

`RideService` depends on interfaces:

```java
FareStrategy
RideMatchingStrategy
```

instead of concrete classes.

Example:
```java
private final FareStrategy fareStrategy;
```

instead of:
```java
private final NormalFareStrategy fareStrategy;
```

Dependencies are injected through constructor injection.

Example:
```java
RideService rideService =
    new RideService(
        matchingStrategy,
        fareStrategy
    );
```

---

## Benefit

- loose coupling
- easier testing
- better extensibility
- runtime configurability

---

# Strategy Pattern Usage

The project heavily uses the Strategy Design Pattern.

## Strategies Used

| Strategy | Purpose |
|---|---|
| FareStrategy | Fare calculation |
| RideMatchingStrategy | Driver assignment |

This removed:
- large if-else chains
- rigid logic
- tightly coupled code

---

# Composition Over Inheritance

The project uses composition instead of deep inheritance.

Example:
```java
RideService HAS-A FareStrategy
```

instead of:
```java
RideService IS-A FareStrategy
```

This improves:
- flexibility
- runtime behavior changes
- maintainability

---

# Exception Handling Improvements

The application validates:
- integer inputs
- decimal inputs
- duplicate IDs
- invalid ride completion
- negative distance

Reusable helper methods were created:
```java
readInt()
readDouble()
readPositiveDouble()
```

This improved:
- code reuse
- user experience
- cleaner main logic

---

# Overall Learning

Through this project, the following concepts were practiced:

- Java OOP
- Encapsulation
- Composition
- Strategy Design Pattern
- SOLID Principles
- Constructor Injection
- Loose Coupling
- Layered Architecture
- Exception Handling
- Collections Framework
- Enums
- Service Layer Design

---

# Conclusion

Applying SOLID principles significantly improved
the structure and maintainability of the project.

The project became:
- modular
- extensible
- loosely coupled
- easier to maintain
- easier to test

The use of Strategy Pattern and service-layer architecture
made the system flexible enough to support future enhancements
with minimal modification to existing code.