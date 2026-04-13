# Retail Inventory Management System

A console-based Java application to manage retail store inventory and sales using JDBC and MySQL.

## Features
- Add, update, delete products
- Track stock levels in real time
- Record sales and auto-update inventory
- View complete sales report with date and amount

## Tech Stack
- Java (Core Java, OOPs, JDBC)
- MySQL 8.0
- MySQL Connector/J 9.6.0

## Database
- `products` table — stores product details
- `sales` table — stores sales records with foreign key to products

## How to Run
1. Create database `inventory_db` in MySQL
2. Run the SQL scripts to create tables
3. Update DB password in `DBConnection.java`
4. Compile: `javac -cp lib\mysql-connector-j-9.6.0.jar src\*.java -d out`
5. Run: `java -cp "out;lib\mysql-connector-j-9.6.0.jar" Main`

## Author
Maheshrao Pawar  
MCA Student | Java Developer  
📧 maheshpawar7239@gmail.com