# Hospital Management System

A web-based Hospital Management System developed using Java Servlets and MySQL.  
This application allows hospital staff to manage patients, doctors, and appointments efficiently through a structured backend and database-driven workflow.

---

## Project Overview

This project is built as a Dynamic Web Application in Eclipse using Jakarta Servlets (Tomcat 10 compatible).  
It performs full CRUD operations using JDBC and MySQL for data persistence.

---

## Features

- Register Patient
- Register Doctor
- Book Appointment
- View Patients
- View Doctors
- View Appointments
- Structured Database Connectivity using JDBC
- Clean HTML and CSS based UI

---

## Tech Stack

- Language: Java (OOP)
- Backend: Jakarta Servlet (Tomcat 10)
- Database: MySQL
- Connectivity: JDBC
- Frontend: HTML, CSS
- IDE: Eclipse (Dynamic Web Project)

---

## Project Structure

### Servlets
- RegisterPatient
- RegisterDoctor
- BookAppointment
- ViewPatients
- ViewDoctors
- ViewAppointments

### Frontend Pages
- welcome.html
- index.html
- registerPatient.html
- registerDoctor.html
- appointments.html
- viewRecords.html
- contact.html

---

## Setup Instructions

### 1. Prerequisites
- JDK 17 or above
- MySQL Server
- Apache Tomcat 10
- Eclipse IDE (Dynamic Web Project support)

### 2. Database Setup

Create database:

```sql
CREATE DATABASE hospital_db;
```

Create required tables (Patients, Doctors, Appointments).

Update database credentials inside your JDBC connection file.

### 3. Configure Tomcat

- Add Apache Tomcat 10 in Eclipse
- Ensure `jakarta.servlet` imports are used
- Add MySQL Connector JAR to project (WEB-INF/lib)

### 4. Run the Project

- Deploy on Tomcat Server
- Access in browser:

```
http://localhost:8080/HospitalManagementSystem
```

---

## Current Scope

- Backend logic completed
- Database integration completed
- Servlet mapping configured
- Frontend forms connected with backend
- Fully functional CRUD operations

---

## Future Improvements

- Authentication (Admin Login)
- Role-Based Access Control
- Dashboard with statistics
- REST API conversion
- Migration to Spring Boot
- Cloud deployment

---

## Author

Jeevan Kumar  
Java Backend Developer  
Focused on building structured backend systems using Java and SQL.