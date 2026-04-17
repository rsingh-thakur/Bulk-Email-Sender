# 📧 Bulk Mail Sender

## 📌 Overview
Bulk Mail Sender is a Java-based application designed to send emails to multiple recipients efficiently. It helps automate email campaigns, notifications, and bulk communication processes.

---

## 🎯 Objective
The main objective of this project is to simplify and automate the process of sending emails to a large number of users, reducing manual effort and ensuring faster communication.

---

## ⚙️ Features
- Send emails to multiple recipients at once
- Support for dynamic email content
- Configurable SMTP settings
- Error handling and logging
- Retry mechanism for failed emails
- Attachment support (optional)

---

## 🏗️ Architecture
- Backend developed using Java and Spring Boot
- REST APIs for triggering email sending
- SMTP protocol used for email delivery
- MySQL database (optional) for storing email logs

---

## 🔄 Workflow
1. User uploads or provides recipient list
2. System processes the email content
3. Emails are sent using SMTP server
4. Logs are maintained for success/failure
5. Retry mechanism handles failed emails

---

## 🧰 Tech Stack
- Java
- Spring Boot
- Hibernate / JPA
- MySQL
- SMTP (JavaMail API)

---

## 🚀 Getting Started

### Prerequisites
- Java 8+
- Maven
- SMTP credentials (Gmail/Outlook)

### Installation
1. Clone the repository
2. Navigate to the project directory
3. Configure SMTP settings in `application.properties`
4. Run the application using:
   ```bash
   mvn spring-boot:run
