# 🚀 Spring Boot + MySQL Dockerized Demo
## 📌 About This Project

### This is a demo Spring Boot API project created for learning and practicing Docker containerization with Spring Boot and MySQL.

### 👉 Please note : 

• This is not a finalized Spring Boot application. <br>

• The main purpose is to demonstrate how to dockerize a Spring Boot app and connect it to a MySQL database using Dockerfile and docker-compose.yml. <br>

• The business logic and API endpoints are minimal, as the focus is entirely on Docker setup and container orchestration. <br>

## 🛠 Getting Started
### 1️⃣ Clone the Repository
git clone https://github.com/your-username/springboot-docker-demo.git <br>
cd springboot-docker-demo <br>

### 2️⃣ Build and Run with Docker
docker-compose up --build

This will:

• Start the MySQL container (with your configured DB, user, and password).

• Build and start the Spring Boot API container.

## ⚙️ Dockerfile

• Located in the root folder.

• Uses an Alpine-based JDK image for lightweight containerization.

• Copies the built JAR file and runs the Spring Boot application.

## ⚙️ Docker Compose

• Defines two services:

1. spring-app → Your Spring Boot API

2. mysql-db → MySQL Database

• Handles networking and environment variable setup between containers.

## 📡 Access the Application

• Spring Boot API → http://localhost:8081

• MySQL Database runs internally on port 3306

## ✅ Notes

• Update application.properties if you change DB name, user, or password.

• This setup is for educational/testing purposes only.
