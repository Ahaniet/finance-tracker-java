# Finance Tracker 
## Overview
This is a simple console-based **Finance Tracker** written in Java.  
The user can track incomes and expenses, see the total balance, and view statistics by category and by account (for example: Cash, Kaspi, Halyk).

## Features
- Add income transactions
- Add expense transactions
- View all transactions
- View total balance
- View summary by category
- View balance by account

## OOP Concepts
- **Encapsulation**: private fields with public getters and setters in the `Transaction` class.
- **Inheritance**: `IncomeTransaction` and `ExpenseTransaction` extend the abstract class `Transaction`.
- **Polymorphism**: array of `Transaction` objects and overridden `getType()` method in subclasses.

## How to Run
1. Make sure you have JDK installed (Java 8+).
2. Compile the project:
   ```bash
   javac *.java
****