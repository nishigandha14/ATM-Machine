
# ATM Machine – Core Java Project

A console-based ATM Machine application developed using Core Java to practise object-oriented programming and implement basic ATM operations.

## About the Project

This project simulates basic ATM functionalities through a menu-driven console application. It allows users to authenticate using an ATM number and PIN, check their balance, deposit and withdraw money, and view their transaction history.

The main goal of building this project was to strengthen my Core Java fundamentals and understand how different programming concepts work together in a practical application.

## Features Implemented

- **ATM Authentication:** Login using an ATM number and PIN.
- **Limited Login Attempts:** Allows a maximum of three login attempts.
- **Balance Enquiry:** Displays the current account balance.
- **Cash Deposit:** Deposits an amount with input validation.
- **Cash Withdrawal:** Withdraws money after checking the available balance.
- **Withdrawal Validation:** Accepts withdrawal amounts in multiples of ₹500.
- **Input Validation:** Prevents zero and negative transaction amounts.
- **Mini Statement:** Displays transaction history with unique transaction IDs.
- **Exception Handling:** Handles invalid menu inputs to prevent unexpected program termination.

## Technologies Used

- Java (Core Java)
- Object-Oriented Programming (OOP)
- Java Collections Framework
- LinkedHashMap
- Exception Handling
- IntelliJ IDEA

## Java Concepts Applied

While developing this project, I practised:

- **Classes and Objects:** Organised the application into separate classes.
- **Encapsulation:** Used private data members with getters and setters.
- **Interfaces:** Defined ATM operations using an interface and implemented them in a separate class.
- **Abstraction:** Used the interface to separate operation definitions from their implementation.
- **Collections:** Used LinkedHashMap to maintain transaction details in insertion order.
- **Exception Handling:** Used try-catch to handle invalid user input.
- **Loops and Conditional Statements:** Managed login attempts and menu-driven operations.

## Project Structure

```text
ATM-Machine/
│
├── ATM.java
├── AtmOperationInterf.java
├── AtmOperationImpl.java
├── MainClass.java
│
└── README.md
```

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Create a Java package named `JavaProgramming` inside the source folder.
4. Place the four Java source files inside that package.
5. Make sure the JDK is configured.
6. Run `MainClass.java`.
7. Follow the console menu to perform ATM operations.

## Demo Login Details

For testing purposes:

- ATM Number: `12345`
- PIN: `123`

These are sample credentials defined in the application.

## Current Limitations

- Account and transaction data are stored in memory.
- Login credentials are currently hardcoded.
- Data is not permanently stored after the application closes.
- The application currently uses a console-based interface.

## Future Enhancements

I am exploring the following improvements:

- Integrating MySQL for permanent data storage.
- Using JDBC to connect the Java application with the database.
- Storing account and transaction details in database tables.
- Improving the application with additional features.

**Note:** MySQL and JDBC integration is planned as a future enhancement and is not yet connected to the current version.

## What I Learned

Building this project helped me gain practical experience with Core Java, object-oriented programming, interfaces, collections and exception handling.

It also helped me understand how to break a problem into smaller operations, organise code into separate classes, validate user inputs and maintain transaction records.

I am continuing to improve my Java fundamentals and enhance this project step by step.

---

**Project Status:** Core Java version completed | MySQL + JDBC integration planned.

**Thank you for visiting my project!**
