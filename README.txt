DRIVEEASE - CAR RENTAL MANAGEMENT SYSTEM
=========================================

This beginner-friendly console project now includes Java syllabus Units I-VI:
- Core Java basics, conditions, loops, arrays and ArrayList
- Classes, objects, constructors, methods and OOP
- Inheritance, abstract class, interface and overriding
- Exception handling and custom exception
- File handling: File and FileWriter (saves invoices)
- JDBC: DriverManager, Connection, Statement, PreparedStatement,
  CallableStatement and ResultSet

REQUIREMENTS
------------
1. Java JDK
2. MySQL Server
3. MySQL Connector/J (JDBC driver JAR)

STEP 1: CREATE DATABASE
-----------------------
Open MySQL Workbench or MySQL command line.
Run the complete setup.sql script.

STEP 2: SET MYSQL PASSWORD
--------------------------
Open DBConnection.java and change:

private static final String USER = "root";
private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

Enter the password you use for MySQL.

STEP 3: ADD MYSQL CONNECTOR/J
-----------------------------
Download MySQL Connector/J from the official MySQL website.
Place the JAR in this project folder and note its exact filename.

STEP 4: COMPILE
---------------
Windows PowerShell example (replace the JAR filename if different):

javac -cp ".;mysql-connector-j-9.x.x.jar" *.java

STEP 5: RUN
-----------
java -cp ".;mysql-connector-j-9.x.x.jar" Main

IMPORTANT: The semicolon in the classpath is for Windows.
On macOS/Linux, use a colon instead.

FEATURES
--------
1. View cars from MySQL database
2. Add a car to MySQL database
3. Rent an available car
4. Return a car
5. View rental records
6. Save each generated invoice as a text file in the invoices folder

JDBC CONCEPTS
-------------
- DriverManager: opens a database connection.
- Connection: represents the connection to MySQL.
- Statement: creates the tables in DBConnection.
- PreparedStatement: inserts, updates and selects records.
- ResultSet: reads rows returned by SELECT.
- CallableStatement: calls get_rental_count procedure in RentalDAO.
- setup.sql: creates the database, tables and stored procedure.

FILE HANDLING
-------------
InvoiceWriter uses File and FileWriter to create invoice text files.
Invoices are saved in the invoices folder next to the program.

NOTES
-----
- This is an academic learning project, not production-ready software.
- Use only your own local MySQL account.
- The project uses simple JDBC code to make the syllabus concepts visible.
