# Factory Design Pattern in Java

A complete Java project demonstrating the **Factory Design Pattern** using a real-world **Payment System** example.

This repository contains two implementations:

* **Without Factory Pattern** – Shows how object creation logic becomes duplicated across multiple classes.
* **With Factory Pattern** – Demonstrates how a Factory centralizes object creation, resulting in cleaner, more maintainable, and loosely coupled code.

---

## Project Structure

```text
factory-design-pattern-java
│
├── without-factory/
│   ├── Payment.java
│   ├── UPIPayment.java
│   ├── CardPayment.java
│   ├── PaypalPayment.java
│   ├── OrderService.java
│   ├── RefundService.java
│   ├── SubscriptionService.java
│   └── Main.java
│
└── with-factory/
    ├── Payment.java
    ├── UPIPayment.java
    ├── CardPayment.java
    ├── PaypalPayment.java
    ├── PaymentFactory.java
    ├── OrderService.java
    ├── RefundService.java
    ├── SubscriptionService.java
    └── Main.java
```

---

# What is the Factory Design Pattern?

The Factory Design Pattern is a **Creational Design Pattern** that provides a centralized way to create objects without exposing the object creation logic to the client.

Instead of creating objects directly using the `new` keyword, the client requests the required object from a Factory class.

---

# Why Do We Need It?

Without the Factory Pattern:

* Object creation logic is duplicated.
* Classes become tightly coupled.
* Adding new implementations requires modifying multiple classes.
* Code becomes harder to maintain.

With the Factory Pattern:

* Object creation is centralized.
* Client code depends on interfaces instead of concrete classes.
* Maintenance becomes easier.
* The application becomes more scalable and easier to extend.

---

# Project Scenario

This project simulates an **Online Payment System** where users can pay using:

* UPI
* Credit Card
* Net Banking

The project demonstrates how payment objects are created:

* Directly inside services (without Factory)
* Through a dedicated `PaymentFactory` (with Factory)

---

# Key Concepts Covered

* Object-Oriented Programming (OOP)
* Interfaces
* Polymorphism
* Loose Coupling
* Separation of Concerns
* Factory Design Pattern
* Code Reusability

---

# Advantages of Factory Pattern

* Centralized object creation
* Reduced code duplication
* Better maintainability
* Improved scalability
* Cleaner business logic
* Easier testing
* Supports SOLID design principles

---

# Real-World Use Cases

* Payment Gateways
* Notification Systems
* Vehicle Management Systems
* Banking Applications
* Document Export Services
* Game Character Creation
* Database Driver Selection

---

# How to Run

1. Clone this repository.

```bash
git clone https://github.com/<your-username>/factory-design-pattern-java.git
```

2. Open the project in your preferred Java IDE.

3. Run the `Main.java` file from either:

* `without-factory`
* `with-factory`

4. Compare both implementations to understand the benefits of the Factory Design Pattern.

---

# Learning Outcomes

After completing this project, you will understand:

* Why Factory Pattern is needed
* Problems with direct object creation
* How Factory Pattern reduces coupling
* How centralized object creation improves code maintainability
* Where Factory Pattern is used in real-world applications

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Factory Design Pattern

---

## Author

**Mugilan**

If you found this project helpful, consider giving it a ⭐ on GitHub.
