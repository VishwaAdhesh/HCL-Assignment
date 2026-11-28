# Core Java — OOPS Design

**Assessment 1 | HCL Training**

---

## 📋 Assessment Overview

This assessment covers 10 Object-Oriented Programming problems using Core Java. Each problem demonstrates one or more key OOP concepts including abstract classes, interfaces, inheritance, method overriding, method overloading, encapsulation, and runtime polymorphism.

---

## 📂 Question Index

| # | Problem Title | OOPS Concepts | Difficulty | Status |
|---|---|---|---|---|
| 1 | [Employee Salary Processing](./assignment_1/) | Abstract Class, Inheritance, Encapsulation, Runtime Polymorphism | ⭐ Easy | ✅ PASS |
| 2 | [Banking Account Management](./assignment_2/) | Inheritance, Method Overriding, Runtime Polymorphism | ⭐ Easy | ✅ PASS |
| 3 | [Online Payment Processing](./assignment_3/) | Interface, Implementation, Runtime Polymorphism | ⭐ Easy | ✅ PASS |
| 4 | [Vehicle Rental System](./assignment_4/) | Inheritance, super(), Method Overriding, Runtime Polymorphism | ⭐⭐ Medium | ✅ PASS |
| 5 | [Employee Performance Bonus](./assignment_5/) | Inheritance, Method Overriding, Method Overloading | ⭐⭐ Medium | ✅ PASS |
| 6 | [Food Delivery Order](./assignment_6/) | Inheritance, Method Overriding, Runtime Polymorphism | ⭐ Easy | ✅ PASS |
| 7 | [Employee Access and Permission System](./assignment_7/) | Interface, Multiple Implementations, Runtime Polymorphism | ⭐⭐ Medium | ✅ PASS |
| 8 | [Online Course Fee Calculation](./assignment_8/) | Abstract Class, Abstraction, Method Overriding | ⭐⭐ Medium | ✅ PASS |
| 9 | [Hospital Billing System](./assignment_9/) | Abstract Class, Abstraction, Method Overriding | ⭐⭐ Medium | ✅ PASS |
| 10 | [E-Commerce Product Pricing](./assignment_10/) | Inheritance, Method Overriding, Runtime Polymorphism | ⭐ Easy | ✅ PASS |

---

## 🔷 Class Hierarchy Summaries

### Q1 — Employee Salary Processing
```
Employee (abstract)
├── FullTimeEmployee   → Salary = monthlySalary
└── ContractEmployee   → Salary = workingDays × dailyRate
```

### Q2 — Banking Account Management
```
BankAccount
├── SavingsAccount     → Balance + (Balance × interestRate / 100)
└── CurrentAccount     → Balance + overdraftLimit
```

### Q3 — Online Payment Processing
```
Payment (interface)
├── CreditCardPayment  → 2% fee
├── UpiPayment         → 0.5% fee
└── WalletPayment      → 1% fee
```

### Q4 — Vehicle Rental System
```
Vehicle
├── Car                → ₹1500/day
├── Bike               → ₹500/day
└── Truck              → ₹3000/day
```

### Q5 — Employee Performance Bonus
```
Employee
├── PermanentEmployee  → Bonus: 20% | Overloaded: 20% + extra%
└── ContractEmployee   → Bonus: 10% | Overloaded: 10% + extra%
```

### Q6 — Food Delivery Order
```
Delivery
├── RegularDelivery    → orderAmount + ₹40
└── ExpressDelivery    → orderAmount + ₹80 + 5% of orderAmount
```

### Q7 — Employee Access and Permission System
```
AccessControl (interface)
├── Developer          → Access Level: 1
├── Manager            → Access Level: 2
└── Administrator      → Access Level: 3
```

### Q8 — Online Course Fee Calculation
```
Course (abstract)
├── ProgrammingCourse  → 10% discount
├── DataScienceCourse  → 15% discount
└── CloudCourse        → 5% discount
```

### Q9 — Hospital Billing System
```
Doctor (abstract)
├── GeneralPhysician   → ₹500 consultation
├── Specialist         → ₹1000 consultation
└── EmergencyDoctor    → ₹1500 + testCharges (overrides calculateTotalBill)
```

### Q10 — E-Commerce Product Pricing
```
Product
├── ElectronicsProduct → 12% discount
├── ClothingProduct    → 20% discount
└── GroceryProduct     → 5% discount
```

---

## ⚙️ How to Compile and Run

```bash
# Navigate to the specific assignment folder
cd "CORE JAVA OOPS/assignment_1"

# Compile all Java files
javac *.java

# Run the program
java Main
```

Provide input via standard input (keyboard or pipe).

**Example — Assignment 1:**
```
Input:
2
105 Arun
24 1500.0

Expected Output:
Employee ID: 105
Employee Name: Arun
Salary: 36000.00
```

---

## 🧪 Testing Status

All 10 programs have been compiled and tested against sample inputs from the official assessment document. Output formatting (2 decimal places) matches the specified expected output exactly.
