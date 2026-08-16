# Razorpay Payment Gateway

A Spring Boot–based payment gateway microservice that integrates Razorpay for creating payment orders and processing payments.

This project is designed as a reusable backend payment service that can be integrated into applications such as e-commerce platforms, smart cafés, booking systems, and other projects requiring online payments.

## 🚀 Features

* Razorpay payment gateway integration
* Create Razorpay orders
* Payment processing through Razorpay Checkout
* Payment verification
* REST APIs using Spring Boot
* Frontend payment interface
* Separation of configuration, controller, and service layers
* Environment-specific handling of Razorpay credentials

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Web
* Maven
* Razorpay Java SDK

### Frontend

* HTML
* CSS
* JavaScript
* Razorpay Checkout

### Tools

* IntelliJ IDEA / Eclipse
* Postman
* Git & GitHub

## 📁 Project Structure

```text
RazorpayGateway/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/paymentGateway/razorpayGateway/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       └── RazorpayGatewayApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       ├── application.properties.example
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

## ⚙️ Configuration

Clone the repository and create your local configuration file:

```text
src/main/resources/application.properties
```

Add your Razorpay credentials:

```properties
spring.application.name=razorpayGateway
razorpay.key.id=YOUR_RAZORPAY_KEY_ID
razorpay.key.secret=YOUR_RAZORPAY_KEY_SECRET
```

> **Important:** Never commit `application.properties` or your Razorpay secret to GitHub. The repository contains `application.properties.example` with placeholder values for reference.

## ▶️ Running the Project

### 1. Clone the repository

```bash
git clone https://github.com/AdarshRaj25/RazorpayGateway.git
```

### 2. Open the project

Open the project in IntelliJ IDEA, Eclipse, or another Java IDE.

### 3. Configure Razorpay

Create:

```text
src/main/resources/application.properties
```

and add your own Razorpay Test API credentials.

### 4. Run the Spring Boot application

Using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd spring-boot:run
```

Or run `RazorpayGatewayApplication.java` directly from your IDE.

## 🔐 Security

Razorpay API credentials are sensitive information.

This project intentionally does **not** include real API credentials in the repository.

The following file is ignored by Git:

```text
application.properties
```

Use:

```text
application.properties.example
```

as a template for local configuration.

## 🤖 AI-Assisted Frontend Development

The frontend interface for this project was developed with the assistance of **AI tools**.

AI was used to help with frontend development, including UI structure, styling, and implementation assistance. The backend architecture, Razorpay integration, API implementation, configuration, debugging, and overall project integration were developed and tested as part of the project development process.

The AI-assisted workflow was used as a development aid rather than as a replacement for understanding or validating the implementation.

## 🎯 Purpose

The primary goal of this project is to understand how payment gateways work in a real backend application and to build a reusable payment service that can later be integrated into larger applications.

Potential integrations include:

* Smart Café applications
* E-commerce applications
* Food ordering systems
* Booking platforms
* Subscription-based applications
* Other Spring Boot microservices

## 📌 Future Improvements

* Add database-based transaction records
* Add payment status tracking
* Implement webhook handling
* Add authentication and authorization
* Add centralized exception handling
* Add transaction history APIs
* Dockerize the service
* Deploy the payment service to a cloud platform
* Add automated tests
* Integrate the service with other microservices

## 👨‍💻 Author

**Adarsh Raj**

GitHub: [AdarshRaj25](https://github.com/AdarshRaj25)

---

**Note:** This project uses Razorpay's Test Mode for development and learning purposes. Do not use test credentials in production.
