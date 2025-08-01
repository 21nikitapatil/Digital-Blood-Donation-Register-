# Digital Blood Donation Register 🩸

A Java-based console application that registers blood donors and matches them with nearby blood requests.

## 🛠️ Tech Stack
- Java
- MySQL
- JDBC

## 📋 Features
- Register blood donors with location and contact details
- Submit urgent blood requests
- Match compatible donors based on blood group and location

## 🧱 Setup
1. Import the `blood_register_schema.sql` into MySQL
2. Update DB credentials in `DBConnection.java`
3. Compile & run using:
```bash
javac src/*.java
java src.Main
```