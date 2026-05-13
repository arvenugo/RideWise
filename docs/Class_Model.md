# Class_Model.md

# Ride Wise - Class Model

## Overview

This document describes the primary classes, relationships, and responsibilities in the Ride Booking System.

---

# Core Classes

## 1. Rider

### Responsibility

Represents a customer who books rides.

### Attributes

```java
private String riderId;
private String name;
private Ride currRide;
```


### Relationships

* Association with Ride
* One Rider can have many Rides

---

## 2. Driver

### Responsibility

Represents a driver who accepts and completes rides.

### Attributes

```java
private String driverId;
private String name;
private Vehicle vehicle;
private boolean available;
```



### Relationships

* Association with Ride
* Composition with Vehicle (optional based on design)

---

## 3. Ride

### Responsibility

Represents a ride booked by a rider.

### Attributes

```java
private String rideId;
private Rider rider;
private Driver driver;
private RideStatus status;
private double distance;
private FareReceipt fareReceipt;
```



### Relationships

* Association with Rider
* Association with Driver
* Composition with FareReceipt

---

## 4. FareReceipt

### Responsibility

Stores fare details for a completed ride.

### Attributes

```java
private double baseFare;
private double distanceFare;
private double totalFare;
```

### Methods

```java
calculateFare();
printReceipt();
```

### Relationships

* Composition with Ride
* FareReceipt lifecycle depends on Ride

---



# Service Classes

## 6. RideService

### Responsibility

Handles ride booking operations.

### Attributes

```java
private RideMatchingStrategy matchingStrategy;
private FareCalculationStrategy fareStrategy;
```

### Methods

```java
bookRide();
assignDriver();
calculateFare();
```

### Relationships

* Uses Strategy Pattern
* Constructor Injection for strategies

---

## 7. PaymentService

### Responsibility

Handles payment processing.

### Methods

```java
processPayment();
refundPayment();
```

---

# Strategy Interfaces

## 8. RideMatchingStrategy

### Responsibility

Defines driver matching logic.

### Methods

```java
findDriver();
```

### Implementations

* NearestDriverStrategy
* HighestRatedDriverStrategy

---

## 9. FareCalculationStrategy

### Responsibility

Defines fare calculation logic.

### Methods

```java
calculateFare();
```

### Implementations

* NormalFareStrategy
* SurgeFareStrategy

---

# Enum Classes

## RideStatus

```java
BOOKED,
STARTED,
COMPLETED,
CANCELLED
```





