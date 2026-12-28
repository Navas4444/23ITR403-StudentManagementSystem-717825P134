# Student Management System

23ITR403 · Assignment 1 · Navas A · 717825P134 · CSE · Individual

## Run in Eclipse

1. Install JDK 17 or 21, Eclipse Enterprise Java with Maven integration, and MySQL 8. Use a local development account with rights on the project database.
2. Choose File → Import → Maven → Existing Maven Projects. Select this directory, then Maven → Update Project. Set the Java compiler to 17.
3. In the run configuration's Environment tab set DB_USER and DB_PASSWORD to your MySQL account values. Keep credentials out of Git. MySQL should listen on localhost port 3306.

4. Run schema.sql and then data.sql once in MySQL Workbench against an empty development schema.
5. Configure Apache Tomcat 10.1 in Servers and set the environment variables in its launch configuration. Add the web module with context root /school and start it. Alternatively run mvn clean package and copy target/school.war to Tomcat's webapps folder.
6. Open http://localhost:8080/school/ (adjust for the server port). Use a local lab instance.

## Features and checks

- Create, list, edit and delete students. Try an existing email to see the duplicate warning.
- Extra fields are semester (1–8, checked by BaseServlet) and hometown (required, up to 80 characters). GPA is on a 0–10 scale.
- Digit 4. Search by name or course. Try AI & DS, reopen the directory and confirm the same three rows. Clear removes the seven-day lastSearch cookie. Clear any active filter if a newly saved row is hidden.
- StudentDAOImpl uses JDBC parameters. The JSP files sit under WEB-INF and the public index forwards to /students.
- For the viva, trace the two bound parameters in search and explain how you would add a third field.

![Directory](screens/directory.png)
![Last search](screens/search.png)
![Update](screens/edit.png)

## Disclosure

ChatGPT (Codex) generated the project code, synthetic data, test procedures and report draft. The student should identify their own changes and describe any further assistance when submitting. This classroom prototype is intended for local use with fictional records.
