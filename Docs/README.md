# Docs — Assignment Documents

**HCL Training | Reference Documentation**

---

## 📋 Document Index

| # | Document | Assessment | Status |
|---|---|---|---|
| 1 | Assessment 1 – Core Java Checkpoint – OOPS Design | Core Java OOP | ✅ Received |
| 2 | Assessment 2 – Git Scenario-Based Assessment | Git | ⏳ Pending |

---

## 📄 Assessment 1 — Core Java Checkpoint: OOPS Design

### Summary

The Core Java OOP checkpoint covers 10 programming problems that test fundamental object-oriented design skills.

### OOPS Concepts Covered

| Concept | Questions |
|---|---|
| Abstract Class | Q1, Q8, Q9 |
| Interface | Q3, Q7 |
| Inheritance | Q1, Q2, Q4, Q5, Q6, Q8, Q9, Q10 |
| Method Overriding | Q1–Q10 |
| Method Overloading | Q5 |
| Encapsulation | Q1 |
| Runtime Polymorphism | Q1–Q10 |
| `super()` Constructor | Q4 |

### Quick Compile & Run Reference

```bash
# From the HCL-Assignment root directory
cd "CORE JAVA OOPS/assignment_N"   # Replace N with 1–10
javac *.java
java Main
```

---

## 🎓 Learning Notes

### Key Java OOP Concepts

**Abstract Class vs Interface**
- Use an **abstract class** when you want to provide partial implementation with shared state.
- Use an **interface** when you want to define a contract with no state.

**Runtime Polymorphism**
- Achieved through method overriding combined with parent/interface type references.
- Enables a single variable reference to call the correct subclass method at runtime.

**Method Overloading**
- Same method name, different parameter signatures.
- Resolved at compile time (compile-time polymorphism).

**`super()` Keyword**
- Used to call a parent class constructor from a derived class.
- Must be the first statement in the derived class constructor.

---

## 📂 Reference Documents Location

The original assessment document (DOCX) is provided by the HCL training program.  
Solutions are independently implemented in `CORE JAVA OOPS/` based on the problem specifications.
