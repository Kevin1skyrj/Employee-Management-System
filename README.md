# 🏢 Employee Management System

A modern, full-stack Employee Management System built with **Spring Boot**, **Thymeleaf**, and **H2 Database**. This web application provides a comprehensive solution for managing employee data with a beautiful, responsive user interface.

![Java](https://img.shields.io/badge/Java-17+-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.3-brightgreen) ![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-blue) ![H2](https://img.shields.io/badge/Database-H2-lightblue)

## 🚀 Features

### ✨ **Core Functionality**
- **Full CRUD Operations** - Create, Read, Update, Delete employees
- **RESTful APIs** - Complete REST endpoints for external integration
- **Responsive Web UI** - Modern, mobile-friendly interface
- **Data Validation** - Server-side validation with error handling

### 🎯 **Advanced Features**
- **Interactive Sorting** - Click column headers to sort data (ascending/descending)
- **Flash Messages** - Success/error notifications for user actions
- **Professional UI** - Modern gradient design with card-based layout
- **Fixed Navigation** - Sticky header with active page highlighting

### 🛠️ **Technical Features**
- **In-Memory Database** - H2 database with web console access
- **Maven Wrapper** - No need for pre-installed Maven
- **Auto Data Loading** - Sample employee data loaded on startup
- **Exception Handling** - Graceful error handling and user feedback

## 📋 Prerequisites

- **Java 17+** installed and configured
- **Web Browser** (Chrome, Firefox, Safari, Edge)
- **Git** (optional, for cloning)

## 🚀 Quick Start

### 1. **Clone the Repository**
```bash
git clone <repository-url>
cd Employee-Management-System
```

### 2. **Run the Application**
```powershell
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### 3. **Access the Application**
- **Main Application**: http://localhost:8080
- **Employee List**: http://localhost:8080/employees
- **REST API**: http://localhost:8080/api/employees
- **H2 Console**: http://localhost:8080/h2-console

## 🌐 Application URLs

| Feature | URL | Description |
|---------|-----|-------------|
| **Home Page** | http://localhost:8080/ | Dashboard with quick actions |
| **Employee List** | http://localhost:8080/employees | View all employees with sorting |
| **Add Employee** | http://localhost:8080/employees/new | Add new employee form |
| **Edit Employee** | http://localhost:8080/employees/{id}/edit | Edit existing employee |
| **REST API** | http://localhost:8080/api/employees | JSON API endpoints |
| **Database Console** | http://localhost:8080/h2-console | H2 database management |

## 🔧 Database Configuration

### **H2 Console Access**
- **JDBC URL**: `jdbc:h2:mem:emsdb`
- **Username**: `sa`
- **Password**: *(leave blank)*

### **Sample Data**
The application automatically loads sample employee data:
- Rajat Pandey (Engineering Department)
- Anita Sharma (HR Department)

## 📊 API Endpoints

### **REST API Documentation**

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/api/employees` | Get all employees | None |
| `GET` | `/api/employees/{id}` | Get employee by ID | None |
| `POST` | `/api/employees` | Create new employee | Employee JSON |
| `PUT` | `/api/employees/{id}` | Update employee | Employee JSON |
| `DELETE` | `/api/employees/{id}` | Delete employee | None |

### **Example API Usage**

**Get All Employees:**
```bash
curl -X GET http://localhost:8080/api/employees
```

**Create New Employee:**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "IT",
    "salary": 75000.00,
    "hireDate": "2024-01-15"
  }'
```

## 🏗️ Project Structure

```
Employee-Management-System/
├── src/main/java/com/conicent/ems/
│   ├── model/              # Entity classes
│   ├── repository/         # Data access layer
│   ├── service/           # Business logic layer
│   ├── web/
│   │   ├── mvc/           # MVC controllers
│   │   ├── rest/          # REST controllers
│   │   └── error/         # Exception handling
│   └── EmployeeManagementSystemApplication.java
├── src/main/resources/
│   ├── templates/         # Thymeleaf templates
│   ├── static/css/        # CSS stylesheets
│   ├── application.properties
│   └── data.sql          # Sample data
├── src/test/             # Unit tests
├── pom.xml              # Maven dependencies
└── README.md
```

## 🎨 UI Features

### **Modern Design**
- **Gradient Background** - Beautiful blue gradient backdrop
- **Card-based Layout** - Clean, organized content presentation
- **Responsive Design** - Works on desktop, tablet, and mobile
- **Smooth Animations** - Fade-in effects and hover transitions

### **Interactive Elements**
- **Sortable Columns** - Click any column header to sort
- **Flash Messages** - Success/error notifications
- **Confirmation Dialogs** - Safety prompts for delete operations
- **Active Navigation** - Current page highlighting

### **Professional Styling**
- **Modern Typography** - Segoe UI font family
- **Consistent Colors** - Professional blue color scheme
- **Hover Effects** - Interactive button and link animations
- **Fixed Footer** - Dark footer with author attribution

## 🔨 Build & Deploy

### **Build JAR File**
```powershell
.\mvnw.cmd clean package
```

### **Run JAR File**
```powershell
java -jar target/employee-management-system-0.0.1-SNAPSHOT.jar
```

### **Run Tests**
```powershell
.\mvnw.cmd test
```

## 🚀 Future Enhancements

- [ ] **Search Functionality** - Find employees by name/email/department
- [ ] **Pagination** - Handle large datasets efficiently
- [ ] **Export Features** - CSV/Excel export capabilities
- [ ] **Photo Upload** - Employee profile pictures
- [ ] **Department Management** - Manage department master data
- [ ] **Authentication** - User login and role-based access
- [ ] **Dark Mode** - Theme switcher
- [ ] **Audit Trail** - Track changes to employee data

## 👨‍💻 Author

**Rajat Pandey**
- 📧 Email: [your-email@example.com]
- 💼 LinkedIn: [Your LinkedIn Profile]
- 🐙 GitHub: [Your GitHub Profile]

## 📄 License

This project is created as part of an internship assignment at **Conicent Technologies**.

---

**Built with ❤️ using Spring Boot and Thymeleaf**