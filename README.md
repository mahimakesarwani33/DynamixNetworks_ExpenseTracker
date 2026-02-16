# DynamixNetworks_ExpenseTracker
A console based Expense tracker in java
This project is a **console‑based Expense Tracker** written in **Java**.  
It helps users manage their personal finances by recording **income and expenses**, organizing them into **categories**, and generating summary **reports**.

---

## Features

### 1. Add Income & Expenses
- Record any financial transaction as either:
  - **Income**
  - **Expense**
- Store:
  - Amount  
  - Category (e.g., Food, Rent, Salary, Entertainment, etc.)  
  - Date (automatically set to the current date)  

### 2. Categorize Transactions
- Each transaction is saved with a **category** so the user can see:
  - How much they spend on **Food**, **Rent**, **Entertainment**, etc.
  - How much income comes from **Salary**, **Freelance**, etc.
- Categories are entered as free‑text, so they are flexible and easy to change.

### 3. View Transaction History
- Displays a list of **all recorded transactions**.
- For each transaction it shows:
  - Type: Income / Expense  
  - Amount  
  - Category  
  - Date  
- Useful for quickly reviewing recent spending and earnings.

### 4. Generate Reports
- Generates a **summary financial report** that includes:
  - Total income  
  - Total expenses  
  - Net balance (Income − Expenses)  
- Because every transaction has a **date**, the code can be easily extended to support:
  - Daily reports  
  - Monthly reports  
  - Yearly reports  
  by filtering transactions based on date ranges.

---

## Technologies Used

- **Language:** Java (console‑based)  
- **Libraries:** Standard Java libraries only (`java.util`, `java.time`)  
- **Interface:** Text‑based menu in the terminal / command prompt  

 Use the menu options:
   - `1` – Add Income  
   - `2` – Add Expense  
   - `3` – View Transaction History  
   - `4` – Generate Report  
   - `5` – Exit  

