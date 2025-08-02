# Java Bank Management System with MySQL

### Features
- Create Account
- Deposit / Withdraw Money
- Check Balance
- List All Accounts

### Technologies
- Java (Core)
- MySQL
- JDBC

### How to Run
1. Create MySQL database using `schema.sql`
2. Add `mysql-connector-java-x.x.x.jar` to classpath
3. Compile and run:
```bash
javac -cp ".;mysql-connector-java-8.0.33.jar" *.java
java -cp ".;mysql-connector-java-8.0.33.jar" BankApp
```