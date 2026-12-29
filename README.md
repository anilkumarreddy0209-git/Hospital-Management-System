# 🏥 Hospital Management System

### A Backend REST API Application using Java & Spring Boot

A Hospital Management System developed to simplify hospital operations by managing departments, doctors, patients, appointments, medical records, and prescriptions.

## 🚀 Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM framework |
| PostgreSQL | Relational database |
| Maven | Dependency management |
| Postman | API testing |
| Eclipse IDE | Development environment |

## ✨ Key Features

- **Department Management:** Create, retrieve, update, and delete departments.
- **Doctor Management:** Manage doctor details, specializations, availability, and departments.
- **Patient Management:** Maintain patient information and retrieve patient details.
- **Appointment Management:** Schedule, retrieve, update status, cancel, and search appointments.
- **Medical Record Management:** Manage diagnosis, treatment, visit dates, and patient medical history.
- **Prescription Management:** Manage medicines, dosage, instructions, and associated medical records.

## 🏗️ Project Architecture

The application follows a layered architecture:

1. Controller Layer – Handles HTTP requests and responses.
2. Service Layer – Contains business logic.
3. Repository Layer – Handles database operations using Spring Data JPA.
4. Entity Layer – Defines database entities and relationships.
5. Exception Layer – Handles application exceptions.


## 📌 API Modules

| Module | Base Endpoint |
|---|---|
| Department | `/department` |
| Doctor | `/doctor` |
| Patient | `/patient` |
| Appointment | `/appointments` |
| Medical Record | `/medical-records` |
| Prescription | `/prescriptions` |

The APIs support CRUD operations and additional searches based on related entity details, dates, names, and statuses.



## ⚙️ How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/Hospital-Management-System.git
   ```

2. Open the project in Eclipse or another Java IDE.

3. Configure your PostgreSQL database.

4. Update your database connection settings in `application.properties`.

5. Build the project using Maven:

   ```bash
   mvn clean install
   ```

6. Run the Spring Boot application.

7. Test the REST APIs using Postman.

## 🎯 Project Objective

The objective of this project is to develop a structured backend application using Spring Boot and REST APIs while implementing object-relational mapping, entity relationships, database integration, and CRUD operations.


Java | Spring Boot (Spring) | SQL

