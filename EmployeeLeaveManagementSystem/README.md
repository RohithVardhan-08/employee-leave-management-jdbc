## 🚀 Employee Leave Management System (Java + JDBC + PostgreSQL)

A fully functional **console-based** Employee Leave Management System built using **Core Java**, **JDBC**, and **PostgreSQL**. This project demonstrates real-world CRUD operations, modular design using DAO pattern, and connection pooling for efficient database access.

---

## 📌 Features

- 👨‍💼 Add New Employee  
- 📝 Apply Leave for Employee  
- 📋 View All Employees  
- 📅 View All Leave Requests  
- 🔍 View Leave Requests by Employee ID  
- ✅ Update Leave Status (Approve / Reject)  
- ❌ Delete Employee (along with their leaves)  
- ❎ Delete Specific Leave  
- 🚪 Exit Application  

---

## 💠 Technologies Used

- 🧐 Core Java (JDK 17)  
- 🔌 JDBC  
- 🐘 PostgreSQL  
- 🪩 Eclipse IDE  
- 📁 Maven (Project Structure)  

---

## 🗓️ Database Schema (PostgreSQL)

### 📋 employees table

| Column     | Type         | Description            |
|------------|--------------|------------------------|
| id         | SERIAL       | Primary key            |
| name       | VARCHAR(100) | Employee full name     |
| department | VARCHAR(50)  | Department of employee |
| email      | VARCHAR(100) | Unique email           |
| phone      | VARCHAR(15)  | Contact number         |

### 📋 leaves table

| Column        | Type        | Description                        |
|---------------|-------------|------------------------------------|
| id            | SERIAL      | Primary key                        |
| employee_id   | INTEGER     | FK → employees(id)                 |
| start_date    | DATE        | Start of leave                     |
| end_date      | DATE        | End of leave                       |
| reason        | TEXT        | Reason for leave                   |
| status        | VARCHAR(20) | Leave status: Pending / Approved / Rejected |

---

## ▶️ How to Run This Project

1. 📂 **Clone** this repository  
   --git clone https://github.com/your-username/employee-leave-management-jdbc.git
   
2. 💡 Import into Eclipse IDE as a Maven Project.

3. 🐘 Setup PostgreSQL Database
   --Create a database: employee_leave_db
   --Run the script: employee_leave_db.sql

4. 🔐 Configure Database Credentials
   --In DBConnectionPool.java, update your PostgreSQL username and password.

5. ▶️ Run Main.java
   --Follow the interactive console menu.
   
## 📂 Project Structure

employee-leave-management-jdbc/
├── src/
│   ├── com/elms/util/         → DBConnectionPool.java
│   ├── com/elms/model/        → Employee.java, Leave.java
│   ├── com/elms/dao/          → EmployeeDAO.java, LeaveDAO.java
│   └── com/elms/main/         → Main.java
├── employee_leave_db.sql      → 📄 PostgreSQL schema
├── README.md                  → 📘 Project documentation
├── .gitignore                 → ⚙️ Git ignored files

## 👨‍💼 Author
Rohith Vardhan
💼 Aspiring Java Developer | Passionate about Backend Systems
📩 rohithvardhan65@gmail.com

