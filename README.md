# Student Management System (Spring Boot + MongoDB)

A complete backend application built using **Spring Boot**, **REST API**, and **MongoDB**.  
This project allows you to manage student details, including name, branch, and more.  
It is fully tested using **Postman** and follows a clean layered architecture.

---

## 🚀 Features
- Add new student
- Update student
- Delete student
- Get all students
- Get student by ID
- MongoDB as database
- REST APIs tested using Postman

---

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot**
- **Spring Web**
- **Spring Data MongoDB**
- **MongoDB Community Server**
- **Postman**

---

## 📂 Project Structure
student-management/
├── controller/
├── service/
├── repository/
├── model/
├── resources/
└── StudentManagementApplication.java

---

## 🔧 Configuration (application.properties)
spring.data.mongodb.uri=mongodb://localhost:27017/studentdb
server.port=8080
spring.application.name=StudentManagement

---

## 📌 API Endpoints

### ➕ Add Student  
`POST /api/students`  
Body:
```json
{
  "name": "Rekha",
  "branch": "ECE"
}


📄 Get All Students

GET /api/students

🔍 Get Student by ID

GET /api/students/{id}

✏️ Update Student

PUT /api/students/{id}
Body:

{
  "name": "Rekha Rapolu",
  "branch": "Java",
  "age": 25
}

🗑️ Delete Student

DELETE /api/students/{id}

**▶️ Run Project**

Install MongoDB & start service

Open project in IntelliJ/VS Code/Spring Tool Suite

In terminal:

mvn spring-boot:run

🧪 Testing with Postman

Import the API collection or manually test with the URLs above.

📘 Author

Rapolu Rekha
Associate Software Engineer
Priacc Innovations Pvt Ltd
Java Full Stack Developer

