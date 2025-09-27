CUSTOMER SURVEY DASHBOARD
This project is a simple web application designed for creating, managing, and viewing customer survey data. It utilizes Java Servlets for backend logic and standard web technologies for the frontend.

Features
Survey Creation/Submission: Allows users to submit responses to a predefined survey.

Data Persistence: Stores survey results in a MySQL database.

Dashboard View: Provides an administrative interface to view aggregated survey results and raw data.

Technology Stack
This application is built using the following technologies:

Backend: Java Servlets - Handles business logic and database communication.
Frontend: HTML5, CSS3, JavaScript	- Provides the user interface (using dashboard.js, style.css).
Database:	MySQL	- Used for data storage (DBConnection.java).
Web Container: Apache Tomcat	- Required to run the compiled Servlets.

Export to Sheets
Setup and Installation
Follow these steps to get a local copy of the project running on your system.

Prerequisites
You need the following software installed on your machine:

JDK (Java Development Kit)

Apache Tomcat (or another Servlet container)

MySQL Server

1. Database Configuration
Create a new database in MySQL named [YOUR_DB_NAME].

Run the SQL script found in [PATH_TO_YOUR_SQL_FILE] to create the necessary tables (e.g., surveys, responses).

Update the connection details in src/DBConnection.java to match your MySQL setup:

Java

// Example:
private static final String URL = "jdbc:mysql://localhost:3306/[YOUR_DB_NAME]";
private static final String USER = "[YOUR_DB_USER]";
private static final String PASSWORD = "[YOUR_DB_PASSWORD]";
2. Deployment
Clone the Repository:

git clone https://github.com/[YOUR-USERNAME]/[YOUR-REPOSITORY-NAME].git
Compile: Compile the Java files in the src/ directory and ensure the compiled .class files are placed in the WEB-INF/classes/ directory. (Your IDE, like Eclipse or IntelliJ, usually handles this automatically.)

Install Libraries: Download the following JAR files and place them in the WEB-INF/lib/ folder (since they were ignored by Git):

javax.servlet-api-4.0.1.jar

mysql-connector-j-9.4.0.jar

json-[2024-DATE].jar (or equivalent JSON library)

Deploy: Package the project as a .war file or copy the entire project folder (CUSTOMER_SURVEY_DASHBOARD) into Tomcat's webapps/ directory.

Start Tomcat.

3. Access the Application
Once Tomcat is running, access the application in your web browser:

Main Page: http://localhost:8080/[YOUR-PROJECT-NAME]/index.html

Survey Page: http://localhost:8080/[YOUR-PROJECT-NAME]/survey.html

Admin Dashboard: http://localhost:8080/[YOUR-PROJECT-NAME]/dashboard.html
