# Report Generation & Analytics

Task ID: JV-AT-005 | Student Code: DAS-AT-005
Remote Java Full Stack Internship - Data Alcott Systems

## Features
- User register / login (Spring Security, BCrypt)
- Custom report builder (choose columns, filter by role)
- Export reports to PDF, Excel, CSV
- Email delivery of reports (Spring Mail)
- Report scheduling (daily / weekly / monthly)
- Analytics dashboard with Chart.js
- Report logs

## Tech Stack
Java 17, Spring Boot 4, Spring Data JPA, Spring Security, Thymeleaf,
MySQL 8, Apache POI, OpenPDF, Spring Mail, Chart.js

## Setup
1. Install Java 17, MySQL 8, Maven
2. Create database: `CREATE DATABASE reports_db CHARACTER SET utf8mb4;`
   (or import `database.sql`)
3. Update DB username/password in `src/main/resources/application.properties`
4. For email, create `src/main/resources/application-local.properties`:
5. spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=nikulbhai801@gmail.com
   spring.mail.password=hslybckaqvwtzjfy
   spring.mail.properties.mail.smtp.auth=true
   spring.mail.properties.mail.smtp.starttls.enable=true
6. 5. Run: `mvn spring-boot:run`
6. Open http://localhost:8080

## Database
Tables: users, report_templates, reports, report_schedules, report_logs, data_sources

## Task link
https://www.freeinternships.in/blog/