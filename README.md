# Banking System Simulator (Java OOP)

A console-based banking application for an OOP course project.

## Features
- Create Savings, Checking, and Credit accounts
- Deposit, withdraw, and transfer money
- View account and transaction lists
- Apply interest to savings accounts
- Search accounts by owner
- Calculate total balance
- Save and load data using text files

## Requirements
- Java JDK 8 or newer
- Visual Studio Code or another Java IDE

## Run in VS Code
1. Open the `BankingSystem` folder in VS Code.
2. Make sure a JDK is installed.
3. Open `src/app/Main.java`.
4. Click **Run** above the `main` method.

## Run from terminal
From the project folder:

```bash
javac -d out src/model/*.java src/service/*.java src/repository/*.java src/exceptions/*.java src/app/*.java
java -cp out app.Main
```

The program creates a `data` folder and saves `accounts.txt` and `transactions.txt` when you choose Save and Exit.

## OOP concepts demonstrated
- Encapsulation: private fields and public methods
- Inheritance: Account -> DepositAccount -> SavingsAccount
- Polymorphism: all account types are stored as `Account`
- Abstraction: abstract Account and interfaces
- Generics: `Repository<T>` and `FileRepository<T>`
- Collections: List, Set, Map
- Streams and lambdas: searching, sorting, totals
- Design pattern: Strategy for interest calculation
- File I/O: persistent text-file storage
- Custom exceptions: missing account and insufficient funds
