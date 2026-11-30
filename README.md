# Expense Tracker

A command line Java app for logging your spending into categorized CSV files and viewing totals for any date range.

## The Problem

Keeping track of money can be difficult if you don't have one place where everything is stored and easy to view. This project aims to give a simple, no account, no internet way to record expenses and answer the question: **"How much did I spend between date X and date Y, and on what?"**

Expenses are split into three broad types (everyday expenses, luxury expenses, and assets) so different kinds of spending don't get mixed together, and each type can be summarized by category over any period.

## How It Works

The program runs as an interactive menu. The user chooses an action, then chooses which expense type to act on.

- **Add:** asks how many expenses to enter, then prompts for amount, category, and date for each one and appends them to the chosen CSV file (writing a header row if the file is new/empty).
- **View:** asks for a start and end date, reads the chosen CSV, skips malformed rows, prints every expense in range, then prints the period total and a breakdown category for each category inputted.
- **Clear:** resets the chosen CSV to just its header row.
- **Exit:** says goodbye and ends the program.

### System Diagram

```mermaid
flowchart TD
    A[User at terminal] --> B[Main menu loop]
    B -->|1| C[addExpense]
    B -->|2| D[viewExpenses]
    B -->|4| E[clearAllExpenses]
    B -->|3| F[exit]
    C --> G[chooseExpenseFile]
    D --> G
    E --> G
    G --> H[(everyday.csv)]
    G --> I[(luxury.csv)]
    G --> J[(assets.csv)]
    D --> K[parseDate / parseAmount]
    K --> L[Period total + category totals]
```


## Tech Stack

| Area | Details |
|---|---|
| Language | Java (JDK 25 or newer; uses the `java.io.IO` console helper) |
| Libraries | Java standard library only (`java.io`, `java.nio.file`, `java.time`, `java.util`) |
| External tools | None |
| Data storage | Plain-text CSV files (`everyday.csv`, `luxury.csv`, `assets.csv`) created in the folder you run the program from |

## Setup and Running

### 1. Install Java

You need **JDK 25 or newer**. Check what you have:

```bash
java -version
```

If it's older than 25, download a JDK from [adoptium.net](https://adoptium.net) or [oracle.com/java](https://www.oracle.com/java/technologies/downloads/).

### 2. Clone the repo

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git
cd YOUR-REPO-NAME
```

### 3. Run it

Java can run a single source file directly, with no separate compile step:

```bash
java Expense_Tracker.java
```

(Or compile first: `javac Expense_Tracker.java` then `java Expense_Tracker`.)

> **Note:** the file must be named `Expense_Tracker.java` to match the class name. No other installs or dependencies are needed.

### Example Session

The input is shown after each prompt.

```
Welcome to your personal Expense Tracker!
Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: , 4 if you want to clear all expenses: 1
Enter 1 for everyday expenses, 2 for luxury expenses, 3 for assets: 1
How many expenses do you want to add? 2
Enter the amount of the expense: 12.50
Enter the category of the expense: Food
Enter date (d/m/yyyy, for example 25/1/2008): 21/1/2008
Enter the amount of the expense: 33
Enter the category of the expense: Transport
Enter date (d/m/yyyy, for example 25/1/2008): 23/1/2008
Expenses added successfully!
Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: , 4 if you want to clear all expenses: 2
Enter 1 for everyday expenses, 2 for luxury expenses, 3 for assets: 1
Enter start date (d/m/yyyy, for example 20/1/2008): 20/1/2008
Enter end date (d/m/yyyy, for example 25/1/2008): 25/1/2008
Amount: 12.5 Category: Food Date: 21/1/2008
Amount: 33.0 Category: Transport Date: 23/1/2008
 
Spent from 2008-01-20 to 2008-01-25: $45.50 (2 expenses)
Spending by category:
  Food: $12.50
  Transport: $33.00
Enter 1 if you want to add an expense, 2 if you want to view your expenses, 3 if you want to exit: , 4 if you want to clear all expenses: 3
Goodbye!
```


The `everyday.csv` file created by this session looks like:

```
Amount,Category,Date
12.50,Food,21/1/2008
33,Transport,23/1/2008
```

### Menu Reference

| Input | Action |
|---|---|
| `1` | Add one or more expenses |
| `2` | View expenses for a date range, with totals |
| `3` | Exit |
| `4` | Clear all expenses in a chosen file (then exits) |

Expense types: `1` = everyday, `2` = luxury, `3` = assets. Dates must be `d/m/yyyy`.

## Roadmap

- [x] Interactive menu loop
- [x] Add multiple expenses in one session
- [x] Separate CSV files for everyday, luxury, and asset expenses
- [x] Automatic CSV header creation
- [x] View expenses by date range (start/end dates auto-swap if reversed)
- [x] Period total and per-category totals
- [x] Skip malformed or incomplete CSV rows when viewing
- [x] Clear all expenses for a chosen file
- [x] Input validation for menu choices, expense type, and dates
- [ ] Validate amount and date at entry time (currently only checked when viewing)
- [ ] Let the user keep using the app after clearing expenses
- [ ] Delete or edit a single expense
- [ ] Confirmation prompt before clearing data
- [ ] Sort category totals by amount
- [ ] Monthly summary view and budget limits
- [ ] Export report to a file

## Demo

Video walkthrough: 
