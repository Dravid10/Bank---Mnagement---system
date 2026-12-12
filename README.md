# Bank Management System

A desktop ATM and bank account app written in Java (Swing) with a MySQL database.

## Features
- Three-step sign-up form that creates a new account with a card number and PIN
- Login with card number and PIN
- Deposit, withdrawal and fast cash
- Balance enquiry and mini statement
- PIN change

## Tech
Java, Swing, JDBC, MySQL

## Running it
1. Create a MySQL database named `bankSystem` with the tables the app uses: `signup`, `Signuptwo`, `signupthree`, `login` and `bank`.
2. Set your database login as environment variables:
   ```
   BANK_DB_USER=root
   BANK_DB_PASSWORD=your-password
   ```
   `BANK_DB_URL` is optional and defaults to `jdbc:mysql://localhost:3306/bankSystem`.
3. Add the MySQL Connector/J jar to the classpath, then run `bank.management.system.Login` from `src/`.
