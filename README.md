# Defence System

## Overview

The Defence System is a Java-based desktop application developed as the Final Coursework for the Object-Oriented Programming (OOP) module.

The application is designed using Java Swing GUI and demonstrates Object-Oriented Programming concepts through communication and coordination between a Main Controller and multiple defence units.

## Features

- Main Controller to manage defence units.
- Multiple defence units: Helicopter, Tank, and Submarine.
- Area clearance status updates.
- Defence strength level management.
- Message communication between the Main Controller and defence units.
- Enable and disable unit controls based on system conditions.
- Graphical User Interface developed using Java Swing.

## OOP Concepts Used

- **Encapsulation** – Managing data and methods within classes.
- **Inheritance** – Defence units inherit common functionality from the SuperDefence class.
- **Abstraction** – Using the DefenseObserver interface.
- **Polymorphism** – Handling different defence units through a common interface.
- **Observer Design Pattern** – Updating defence units when the Main Controller changes system information.

## Technologies Used

- Java
- Java Swing
- NetBeans IDE 17
- Object-Oriented Programming (OOP)

## Project Structure

```text
DefenceSystem/
│
├── src/
│   └── defencesystem/
│       ├── DefenseObserver.java
│       ├── MainController.java
│       ├── SuperDefence.java
│       ├── Helicopter.java
│       ├── Tank.java
│       ├── Submarine.java
│       ├── Strength.java
│       └── Demo.java
│
├── nbproject/
├── build.xml
└── manifest.mf
```

## How to Run

1. Clone this repository.
2. Open NetBeans IDE 17.
3. Select File → Open Project.
4. Select the DefenceSystem project folder.
5. Open the project.
6. Run the Demo.java file to start the application.

## Academic Project

This project was developed as the Final Coursework for the Object-Oriented Programming (OOP) module.

---

**Developed by:** Roneth Methnada
