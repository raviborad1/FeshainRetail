#  Fashion E-Retail Platform – Order Processing & Payment Module

###  Project Overview
This project is developed as part of **ICT602 – Software Engineering (Assignment 3, Part A)** at the **Victorian Institute of Technology (VIT)**.  
It represents the **Design and Implementation** phase of a **Fashion E-Retail Platform**, focusing on the **Order Processing and Payment module** implemented using **Java** and the **Model–View–Controller (MVC)** architecture.

The system demonstrates object-oriented principles, including encapsulation, inheritance, and polymorphism, while integrating key design patterns such as **Strategy** (for payment selection) and **Singleton** (for the payment service).

---

###  Key Features
- Create a new order for a registered customer.  
- Add multiple products to an order dynamically.  
- Calculate total order value automatically.  
- Process payment through multiple methods (Credit Card / PayPal).  
- Display confirmation and transaction summary through the view layer.  
- Demonstrate MVC architecture with separation of concerns.  

---

###  System Architecture
- **Architecture Type:** Model–View–Controller (MVC)  
- **Programming Language:** Java (JDK 17 or higher)  
- **Design Patterns Used:** Strategy Pattern, Singleton Pattern  
- **Environment:**  
  - IDE: IntelliJ IDEA / Eclipse / VS Code  
  - Java Version: 17+  
  - OS: Cross-platform (Windows, macOS, Linux)  

---

###  Project Folder Structure
```
/FashionERetail
│
├── model
│   ├── Product.java
│   ├── Customer.java
│   ├── Order.java
│   ├── Payment.java
│   ├── PaymentStrategy.java
│   ├── CreditCardPayment.java
│   └── PayPalPayment.java
│
├── controller
│   └── OrderController.java
│
├── view
│   └── OrderView.java
│
└── App.java
```

---

###  How to Run the Application
1. **Compile the Code**
   ```bash
   javac App.java
   ```

2. **Run the Application**
   ```bash
   java App
   ```

3. **Expected Output**
   ```
   Initiating payment process...
   Processing credit card payment for Alice Johnson
   Amount: $149.49

   === ORDER DETAILS ===
   Customer: Alice Johnson
   Order ID: 5001
   Total: $149.49
   Payment Complete: true
   ======================
   ```

---

###  Module Description
This module demonstrates the **Order Processing and Payment** functionality of the Fashion E-Retail Platform.  
It handles product management, order creation, and payment processing using polymorphic payment strategies.  
The design adheres to OOP principles and MVC architecture, ensuring modularity, scalability, and ease of maintenance.

---

###  Class Descriptions
| Class | Purpose |
|-------|----------|
| **Product** | Represents individual fashion items with ID, name, and price. |
| **Customer** | Stores customer identity and contact details. |
| **Order** | Manages ordered products, total calculation, and payment processing. |
| **PaymentStrategy** | Interface for flexible payment methods. |
| **CreditCardPayment / PayPalPayment** | Implement payment logic for each method. |
| **Payment** | Singleton class handling centralized payment processing. |
| **OrderController** | Controls workflow between user, model, and view. |
| **OrderView** | Displays order summary and payment confirmation. |

---

###  Design Patterns Used
- **Strategy Pattern:** Enables runtime selection of payment methods.  
- **Singleton Pattern:** Ensures a single payment service instance for all transactions.  
- **MVC Pattern:** Separates logic, data, and presentation layers to improve maintainability.  

---

###  Testing
- **Unit Testing:** Each class can be tested using JUnit (e.g., for order creation, payment success).  
- **Integration Testing:** Validates interaction between controller, model, and view components.  
- **Manual Testing:** Verified correct calculation of order totals and payment completion messages.

---