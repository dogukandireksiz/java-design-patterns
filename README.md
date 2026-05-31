# 📐 Java Design Patterns Comprehensive Guide

> **A collection of standard GoF (Gang of Four) Design Patterns implemented in Java.**

This repository serves as an educational resource and reference implementation for various object-oriented design patterns. It contains practical, real-world examples to demonstrate how these patterns can be applied to solve common software design problems effectively.

---

## 🗂️ Project Structure

The repository is organized by design pattern. Each directory contains a standalone Java project with its own source (`src`) files.

```
DesignPatternFinal/
├── Adapter/             # Structural Pattern
├── BuilderMethod/       # Creational Pattern
├── Decorator/           # Structural Pattern
├── FactoryMethod/       # Creational Pattern
├── Iterator/            # Behavioral Pattern
├── Mediator/            # Behavioral Pattern
├── Prototype/           # Creational Pattern
├── Singleton/           # Creational Pattern
└── Strategy/            # Behavioral Pattern
```

---

## 🧩 Implemented Patterns

### 1. Adapter Pattern (Structural)
Allows objects with incompatible interfaces to collaborate.
- **Example Use Cases:** 
  - Adapting a `GlobalStripeService` (which uses USD) to a `LocalPayment` interface (which uses TRY) by applying an exchange rate.
  - Adapting a `LegacyFirewall` to a modern `ModernSIEM` logging interface.

### 2. Strategy Pattern (Behavioral)
Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
- **Example Use Cases:** 
  - Dynamically switching between different payment methods (`CreditCardPayment`, `CryptoPayment`).
  - Applying various discount strategies (`FlatRateDiscount`, `PercentageDiscount`, `HighSpenderDiscount`) in a shopping cart.

### 3. Singleton Pattern (Creational)
Ensures a class has only one instance, while providing a global access point to this instance.
- **Example Use Cases:**
  - Managing application-wide configurations (`InnjoyConfigManager`).
  - Centralized audit logging (`InnjoyAuditLogger`).

### 4. Builder Pattern (Creational)
Lets you construct complex objects step by step. The pattern allows you to produce different types and representations of an object using the same construction code.

### 5. Factory Method (Creational)
Provides an interface for creating objects in a superclass, but allows subclasses to alter the type of objects that will be created.

### 6. Prototype Pattern (Creational)
Lets you copy existing objects without making your code dependent on their classes.

### 7. Decorator Pattern (Structural)
Lets you attach new behaviors to objects by placing these objects inside special wrapper objects that contain the behaviors.

### 8. Iterator Pattern (Behavioral)
Lets you traverse elements of a collection without exposing its underlying representation (list, stack, tree, etc.).

### 9. Mediator Pattern (Behavioral)
Lets you reduce chaotic dependencies between objects. The pattern restricts direct communications between the objects and forces them to collaborate only via a mediator object.

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 8 or higher**
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code.

### How to Run
Since each pattern is maintained as a separate sub-project (IntelliJ IDEA modules), you can run them individually. 

1. Open the project in your IDE.
2. Navigate to the `src` folder of the specific pattern you want to explore.
3. Locate the `Main.java` or specific execution class (e.g., `Main1.java`).
4. Run the `main` method.

---

## 🛠️ Technologies
- **Language:** Java
- **IDE Structure:** IntelliJ IDEA Module structures (`.iml`)

---

## 👤 Author
**Doğukan Direksiz** 

---

## 📄 License
This project is open-source and provided for educational purposes. Feel free to explore, clone, and use the code to learn more about Java Design Patterns.
