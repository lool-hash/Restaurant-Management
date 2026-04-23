# Restaurant Management System

A comprehensive Java-based restaurant management application that provides functionality for administrators, employees, and customers to manage restaurant operations, including meal management, order processing, and customer loyalty programs.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [System Architecture](#system-architecture)
- [Technologies Used](#technologies-used)
- [How to Run](#how-to-run)
- [User Roles & Functionality](#user-roles--functionality)
- [Data Storage](#data-storage)
- [Classes Overview](#classes-overview)
- [Default Credentials](#default-credentials)

## 🎯 Overview

The Restaurant Management System is a Java desktop application designed to streamline restaurant operations. It provides role-based access to three types of users: Administrators, Employees, and Customers. The system manages meals, customer records, orders, and maintains a loyalty rewards program.

## ✨ Features

### Admin Features
- **Employee Management**: Add, view, update, and remove employees
- **Meal Management**: Create, view, and manage restaurant meals with pricing
- **Order Monitoring**: Track all orders placed in the system
- **System Administration**: Full control over restaurant operations

### Employee Features
- **Customer Management**: Register and manage customer information
- **Order Processing**: Create and process customer orders
- **Meal Access**: View available meals and their details
- **Customer Service**: Assist customers with ordering and information

### Customer Features
- **Menu Browsing**: View all available meals with prices
- **Order Placement**: Place orders for meals
- **Loyalty Program**: Register for and earn loyalty points with every purchase
- **Loyalty Benefits**: Redeem loyalty points for discounts (1 loyalty point = 0.1% discount)
- **Account Management**: View loyalty points and discount equivalents

## 📁 Project Structure

```
RestaurantManagementSystem/
│
├── src/                           # Source code directory
│   ├── Main.java                  # Application entry point
│   ├── User.java                  # Base class for all users
│   ├── Admin.java                 # Admin user implementation
│   ├── Employee.java              # Employee user implementation
│   ├── Customer.java              # Customer class (non-extending User)
│   ├── Meal.java                  # Meal information class
│   ├── Order.java                 # Order information class
│   ├── OrderItem.java             # Individual order item details
│   ├── Notification.java          # Notification system
│   ├── FileHandler.java           # File I/O operations
│   ├── AdminGUI.java              # Admin GUI interface
│   ├── EmployeeGUI.java           # Employee GUI interface
│   ├── CustomerGUI.java           # Customer GUI interface
│   └── RestaurantGUI.java         # Main GUI launcher
│
├── data/                          # Data storage directory
│   ├── admins.txt                 # Administrator records
│   ├── employees.txt              # Employee records
│   ├── customers.txt              # Customer records
│   ├── meals.txt                  # Menu items
│   └── orders.txt                 # Order history
│
├── build/                         # Compiled classes
│   └── classes/
│       └── aligui/
│
├── nbproject/                     # NetBeans IDE project files
│   ├── build-impl.xml
│   ├── project.properties
│   ├── project.xml
│   └── private/
│
├── build.xml                      # Ant build configuration
├── manifest.mf                    # Java manifest file
└── README.md                      # This file

```

## 🏗️ System Architecture

### Class Hierarchy

```
User (Base Class)
├── Admin (extends User)
│   └── Admin-specific operations
│
└── Employee (extends User)
    └── Employee-specific operations

Customer (Standalone Class)
└── Customer information and loyalty management

Supporting Classes:
├── Meal        - Represents menu items
├── Order       - Represents customer orders
├── OrderItem   - Individual items within an order
├── FileHandler - Persistence layer
├── Notification - Alert system
```

### Data Flow

1. **User Authentication**: System validates credentials through User class hierarchy
2. **Data Persistence**: FileHandler manages all read/write operations to data files
3. **Role-Based Access**: Different menus and operations based on user role
4. **Order Processing**: Employees create orders, system stores in orders.txt
5. **Loyalty System**: Customers earn and redeem points through orders

## 💻 Technologies Used

- **Language**: Java
- **IDE**: NetBeans
- **Build Tool**: Apache Ant
- **GUI Framework**: Java Swing (for GUI components)
- **File Storage**: Text files (.txt)
- **Architecture**: Object-Oriented Programming (OOP)

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- NetBeans IDE (optional, but recommended)

### Running the Application

**Method 1: Using NetBeans IDE**
1. Open the project in NetBeans
2. Press `F6` or click **Run > Run Project**
3. The main menu will appear in the console

**Method 2: Using Command Line**
```bash
# Navigate to project directory
cd RestaurantManagementSystem

# Compile the project using Ant
ant build

# Run the application
ant run

# Or directly run the compiled class
java -cp build/classes Main
```

**Method 3: Using GUI**
1. Run the application as described above
2. To launch the GUI instead of console:
   - Uncomment GUI-related code in Main.java
   - Run `RestaurantGUI.java`

## 👥 User Roles & Functionality

### Administrator Role
**Default Credentials:**
- Username: `sara`
- Password: `sara123`
- ID: `A001`

**Menu Options:**
```
1. Add Employee          - Register new staff members
2. List Employees        - View all employees
3. Update Employee       - Modify employee information
4. Remove Employee       - Delete employee records
5. Add Meal              - Create new menu items
6. List Meals            - View all meals
7. View All Orders       - Monitor order history
8. Exit                  - Logout from admin panel
```

### Employee Role
**Features:**
- Login with employee credentials
- Add new customers to the system
- Create and process customer orders
- View available meals
- View customer loyalty information

**Menu Options:**
```
1. Add Customer          - Register new customer
2. Create Order          - Process customer orders
3. View Meals            - Browse menu
4. View Customer Loyalty - Check loyalty points
5. Exit                  - Logout from employee panel
```

### Customer Role
**Features:**
- Browse available meals without authentication
- View meal prices
- Register for loyalty program
- Place orders
- Track loyalty points and benefits

**Menu Options:**
```
1. View Meals            - Browse menu
2. Place Order           - Order meals
3. Register Loyalty      - Join loyalty program
4. View Loyalty Points   - Check points and discounts
5. Exit                  - Logout
```

## 💾 Data Storage

All data is persisted in plain text files located in the `data/` directory:

### File Formats

**admins.txt**
```
ID,Username,Password,Name
A001,sara,sara123,Sara Admin
```

**employees.txt**
```
ID,Password,Name,Job
E001,pass123,John,Chef
E002,pass456,Mary,Waiter
```

**customers.txt**
```
ID,Name,Phone,LoyaltyPoints
C001,Ahmed,0501234567,50
C002,Fatima,0509876543,100
```

**meals.txt**
```
ID,Name,Price
M001,Biryani,25.50
M002,Kebab,15.00
M003,Hummus,8.75
```

**orders.txt**
```
OrderID,CustomerID,MealID,Quantity
ORD001,C001,M001,2
ORD002,C002,M002,1
```

## 📦 Classes Overview

### User.java
Base class providing core user functionality:
- User authentication
- Profile information management
- Login/logout operations
- Information update capabilities

### Admin.java
Extends `User` class, provides administrative operations:
- Employee management (CRUD operations)
- Meal management
- Order monitoring
- System configuration

### Employee.java
Extends `User` class, provides operational features:
- Customer registration
- Order creation and processing
- Meal information access
- Customer loyalty queries

### Customer.java
Independent class for customer information:
- Personal details and contact information
- Loyalty program registration
- Points accumulation and redemption
- Discount calculation

### Meal.java
Represents menu items:
- Meal ID, name, and price
- Menu management support

### Order.java
Represents customer orders:
- Order ID and customer reference
- Meal selection and quantity
- Order tracking

### FileHandler.java
Manages all file I/O operations:
- Initialize data files
- Read data from files
- Write data to files
- Data persistence layer

### Notification.java
Handles system notifications and alerts

### GUI Classes
- `AdminGUI.java` - Administrative interface
- `EmployeeGUI.java` - Employee operations interface
- `CustomerGUI.java` - Customer service interface
- `RestaurantGUI.java` - Main GUI launcher

## 🔐 Default Credentials

| Role | Username | Password | ID |
|------|----------|----------|-----|
| Admin | sara | sara123 | A001 |

**Note:** Employee and Customer credentials can be created through the respective user management interfaces.

## 📝 Notes

- The system uses CSV format for data storage
- Data is stored locally in text files (no database)
- The application supports both console and GUI interfaces
- Loyalty points are earned at a rate determined by order values
- Discount calculation: 1 loyalty point = 0.1% discount

## 🔄 Workflow Example

**Typical Customer Journey:**
1. Customer accesses the system
2. Views available meals
3. Registers for loyalty program (starts with 0 points)
4. Contacts an employee to place an order
5. Employee creates order in the system
6. Order is recorded and customer earns loyalty points
7. Customer can redeem loyalty points for future discounts

## 🛠️ Future Enhancements

Possible improvements for the system:
- Database integration (MySQL/PostgreSQL)
- Enhanced GUI with better UX
- Real-time order status tracking
- Payment gateway integration
- Invoice generation
- Restaurant analytics and reporting
- Multi-language support

---

**Version:** 1.0  
**Last Updated:** April 2026  
**Developer:** Restaurant Management Team

#   R e s t a u r a n t - M a n a g e m e n t  
 