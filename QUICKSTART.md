# Quick Start Guide - BFHL API

## ✅ All Files Generated Successfully!

Your Spring Boot REST API is complete with all required files:

### Core Application Files
- ✅ `BfhlApplication.java` - Main Spring Boot application
- ✅ `BfhlController.java` - REST endpoints (`/health` and `/bfhl`)
- ✅ `BfhlService.java` - Business logic + Gemini AI integration
- ✅ `GlobalExceptionHandler.java` - Exception handling
- ✅ `BfhlRequest.java` & `BfhlResponse.java` - DTOs
- ✅ `pom.xml` - Maven configuration

## 🚀 How to Run the Application

### Option 1: Install Maven (Recommended)

**Windows (using Chocolatey):**
```powershell
choco install maven
```

**Windows (Manual):**
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add `C:\Program Files\Apache\maven\bin` to PATH
4. Restart PowerShell

**Then run:**
```bash
mvn clean spring-boot:run
```

### Option 2: Use an IDE (Easiest!)

**IntelliJ IDEA (Recommended):**
1. Download IntelliJ IDEA Community Edition (free): https://www.jetbrains.com/idea/download/
2. Open the project folder: `File` → `Open` → Select `C:\Users\SANDHU\Desktop\New folder`
3. Wait for dependencies to download (bottom right corner)
4. Right-click `BfhlApplication.java` → `Run 'BfhlApplication'`

**VS Code:**
1. Install "Extension Pack for Java"
2. Open the project folder
3. Press F5 or click "Run" above the `main` method in `BfhlApplication.java`

**Eclipse:**
1. `File` → `Import` → `Existing Maven Projects`
2. Select the project folder
3. Right-click project → `Run As` → `Spring Boot App`

### Option 3: Use Maven Wrapper (Already Set Up!)

The Maven wrapper files are already in your project. Try:
```bash
.\mvnw.cmd clean spring-boot:run
```

## 📡 API Endpoints

Once running, the API will be available at `http://localhost:8080`

### 1. Health Check
```bash
GET http://localhost:8080/health
```

**Response:**
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in"
}
```

### 2. BFHL Operations
```bash
POST http://localhost:8080/bfhl
```

**Examples:**

**Fibonacci:**
```json
{"fibonacci": 7}
```

**Prime Numbers:**
```json
{"prime": [1,2,3,4,5,6,7,8,9,10]}
```

**LCM:**
```json
{"lcm": [12,15,20]}
```

**HCF:**
```json
{"hcf": [12,18,24]}
```

**AI (Gemini):**
```json
{"AI": "What is the capital of France?"}
```

## 🧪 Testing with cURL

```bash
# Health check
curl http://localhost:8080/health

# Fibonacci
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"fibonacci\": 7}"

# AI
curl -X POST http://localhost:8080/bfhl -H "Content-Type: application/json" -d "{\"AI\": \"Capital of India?\"}"
```

## 🔧 Troubleshooting

### "mvn is not recognized"
- Maven is not installed. Use Option 1 or Option 2 above.

### "Java version mismatch"
- The project is configured for Java 25 (matching your installed version)
- If you have a different Java version, update `<java.version>` in `pom.xml`

### Port 8080 already in use
- Change the port in `application.properties`:
  ```properties
  server.port=8081
  ```

## 📁 Project Structure

```
C:\Users\SANDHU\Desktop\New folder\
├── pom.xml                                    # Maven configuration
├── mvnw.cmd                                   # Maven wrapper (Windows)
├── run.bat / run.ps1                          # Helper scripts
├── README.md                                  # Full documentation
└── src/main/
    ├── java/com/qualifier/bfhl/
    │   ├── BfhlApplication.java               # Main app
    │   ├── controller/BfhlController.java     # Endpoints
    │   ├── service/BfhlService.java           # Business logic
    │   ├── dto/                               # Data Transfer Objects
    │   └── exception/GlobalExceptionHandler.java
    └── resources/application.properties       # Configuration
```

## 🎯 Next Steps

1. **Choose a method** from the options above
2. **Run the application**
3. **Test the endpoints** using cURL or Postman
4. **Deploy** to cloud (Heroku, AWS, Azure, etc.)

---

> **Note:** The easiest way to run this is using IntelliJ IDEA Community Edition (free). It will handle all dependencies automatically!
