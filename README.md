# BFHL API - Qualifier 1

Production-ready Spring Boot REST API for Qualifier 1.

## 📋 Project Details

- **Language:** Java 17
- **Framework:** Spring Boot 3.2.0
- **Build Tool:** Maven
- **Dependencies:** Spring Web, Lombok, Validation

## 🔑 Hardcoded Credentials

- **Email:** jagpreet.27@chitkara.edu.in
- **Gemini API Key:** AIzaSyDiZ7NW7dtbuzOGP2YTXEWa6v0wPUKDYX8

## 🚀 Quick Start

### Build the project
```bash
mvn clean install
```

### Run the application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### 1. Health Check
**GET** `/health`

**Response:**
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in"
}
```

### 2. BFHL Operations
**POST** `/bfhl`

#### Operations:

**Fibonacci** - Generate first N fibonacci numbers
```json
{
  "fibonacci": 5
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": [0, 1, 1, 2, 3]
}
```

**Prime** - Filter prime numbers from array
```json
{
  "prime": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": [2, 3, 5, 7]
}
```

**LCM** - Calculate LCM of array
```json
{
  "lcm": [12, 15, 20]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": 60
}
```

**HCF** - Calculate HCF/GCD of array
```json
{
  "hcf": [12, 18, 24]
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": 6
}
```

**AI** - Ask Google Gemini (one-word answer)
```json
{
  "AI": "What is the capital of France?"
}
```
Response:
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": "Paris"
}
```

## ❌ Error Response Format

All errors return:
```json
{
  "is_success": false,
  "official_email": "jagpreet.27@chitkara.edu.in",
  "data": "Error message"
}
```

## 🧪 Testing with cURL

```bash
# Health check
curl http://localhost:8080/health

# Fibonacci
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"fibonacci\": 7}"

# Prime
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"prime\": [1,2,3,4,5,6,7,8,9,10]}"

# LCM
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"lcm\": [12,15,20]}"

# HCF
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"hcf\": [12,18,24]}"

# AI
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"AI\": \"What is the capital of India?\"}"
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/qualifier/bfhl/
│   │   ├── BfhlApplication.java          # Main Spring Boot application
│   │   ├── controller/
│   │   │   └── BfhlController.java       # REST endpoints
│   │   ├── service/
│   │   │   └── BfhlService.java          # Business logic & Gemini integration
│   │   ├── dto/
│   │   │   ├── BfhlRequest.java          # Request DTO
│   │   │   └── BfhlResponse.java         # Response DTO
│   │   └── exception/
│   │       └── GlobalExceptionHandler.java # Exception handling
│   └── resources/
│       └── application.properties         # Configuration
└── pom.xml                                # Maven dependencies
```

## ✨ Features

- ✅ CORS enabled for all origins
- ✅ Global exception handling
- ✅ RestClient for external API calls
- ✅ Lombok for reduced boilerplate
- ✅ Validation support
- ✅ Production-ready error handling
- ✅ Google Gemini AI integration

## 🔧 Configuration

The application runs on port **8080** by default. You can change this in `application.properties`:
```properties
server.port=8080
```
