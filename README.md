# 🔍 Mystery Solver – Mystery Investigation System

A Java-based Mystery Investigation System that brings detective-style problem-solving into an interactive application. The project allows users to manage mystery cases, investigate information, and organize suspects and other case-related details through a structured system.

Built using **Java, Object-Oriented Programming (OOP), and Database Connectivity**, this project demonstrates the practical implementation of software development concepts.

## 📌 Project Overview

Mystery Solver is designed to provide a structured approach to handling mystery investigations. It uses Java classes and objects to represent different entities involved in an investigation and separates application functionality into different layers for better code organization and maintainability.

The project focuses on applying core Java concepts to a practical, real-world-inspired problem.

## ✨ Key Features

- **Case Management:** Organize and manage mystery investigation cases.
- **Detective Management:** Handle detective-related information.
- **Suspect Management:** Maintain information about suspects involved in investigations.
- **Person Management:** Represent and manage individuals associated with cases.
- **Database Connectivity:** Connect the Java application to a relational database.
- **Modular Architecture:** Separate models, services, database connectivity, and user interface components.
- **Console-Based Interface:** Interact with the application through a structured console interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| JDBC | Database connectivity |
| SQL | Database operations |
| MySQL / Configured SQL Database | Data storage |
| VS Code | Development environment |
| Git & GitHub | Version control |

## 🏗️ Project Architecture

The project follows a modular structure to keep different responsibilities separate.

```text
Mystery-Solver/
│
├── src/
│   ├── Main.java
│   ├── DBConnection.java
│   │
│   ├── model/
│   │   ├── Case.java
│   │   ├── Detective.java
│   │   ├── Person.java
│   │   └── Suspect.java
│   │
│   ├── service/
│   │   └── [Service Classes]
│   │
│   └── [Console UI Classes]
│
├── database/
│   └── [Database Scripts]
│
├── README.md
└── .gitignore
```

*Note: The structure above illustrates the main architectural components. Refer to the actual repository for the complete folder and file structure.*

## 🧠 Concepts Implemented

This project demonstrates several important Java programming concepts:

- **Object-Oriented Programming:** Classes and objects to represent real-world entities.
- **Encapsulation:** Organizing data and methods within classes.
- **Abstraction:** Separating implementation details from application functionality.
- **Inheritance:** Reusing common properties and behaviours where applicable.
- **Polymorphism:** Supporting flexible object behaviour where applicable.
- **Modular Programming:** Dividing the application into models, services, and interface components.
- **Exception Handling:** Handling potential runtime and database-related errors.
- **JDBC:** Establishing connections and executing database operations.

## ⚙️ Installation and Setup

Follow these steps to run the project locally.

### 1. Clone the Repository

```bash
git clone https://github.com/sakshi-kumari03/mystery-solver.git
```

### 2. Open the Project

Open the cloned project folder in VS Code or any Java-compatible IDE.

### 3. Configure Java

Make sure Java JDK is installed and configured on your system.

Check your Java installation:

```bash
java -version
javac -version
```

### 4. Configure the Database

- Install and configure the database system used by the project.
- Create the required database.
- Execute the provided SQL scripts, if included.
- Update the database connection details in `DBConnection.java`.
- Ensure the appropriate JDBC driver is available.

**Important:** Use your own database credentials and do not upload passwords to GitHub.

### 5. Run the Application

Locate `Main.java` and run the main application entry point through your IDE.

If your project uses packages or external libraries, configure the classpath and dependencies accordingly.

## 📚 Learning Outcomes

Through this project, we gained practical experience in:

- Applying Java OOP principles in a complete application.
- Designing modular and maintainable Java programs.
- Connecting Java applications with relational databases.
- Organizing project files using a structured architecture.
- Implementing database operations using JDBC.
- Understanding the relationship between application logic and database management.

## 🚀 Future Improvements

Some possible enhancements for the project include:

- Adding a graphical user interface (GUI).
- Introducing more complex investigation workflows.
- Implementing advanced search and filtering.
- Adding detailed investigation reports.
- Improving data validation and error handling.

## 👩‍💻 Author

**Sakshi Singh**

GitHub: [@sakshi-kumari03](https://github.com/sakshi-kumari03)

**Project Repository:** [Mystery Solver](https://github.com/sakshi-kumari03/mystery-solver)

---

⭐ If you find this project interesting, consider giving the repository a star!

