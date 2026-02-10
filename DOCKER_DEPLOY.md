# BFHL API - Docker Deployment Guide

## 🐳 Docker Deployment

This Spring Boot application is ready for deployment on Render or any Docker-compatible platform.

### Build Docker Image

```bash
docker build -t bfhl-api .
```

### Run Docker Container Locally

```bash
docker run -p 8080:8080 bfhl-api
```

The API will be available at `http://localhost:8080`

## 🚀 Deploy to Render

### Option 1: Using Render Dashboard

1. Go to [Render Dashboard](https://dashboard.render.com/)
2. Click "New +" → "Web Service"
3. Connect your GitHub repository
4. Configure:
   - **Name:** bfhl-api
   - **Environment:** Docker
   - **Region:** Choose closest to you
   - **Branch:** main
   - **Dockerfile Path:** ./Dockerfile
5. Click "Create Web Service"

### Option 2: Using render.yaml

Create a `render.yaml` file in your project root:

```yaml
services:
  - type: web
    name: bfhl-api
    env: docker
    dockerfilePath: ./Dockerfile
    plan: free
    healthCheckPath: /health
    envVars:
      - key: JAVA_OPTS
        value: "-Xmx512m -Xms256m"
```

Then deploy via Render dashboard by connecting the repository.

## 📡 API Endpoints

### Health Check
```
GET /health
```

**Response:**
```json
{
  "is_success": true,
  "official_email": "jagpreet.27@chitkara.edu.in"
}
```

### BFHL Operations
```
POST /bfhl
```

**Examples:**

**Fibonacci:**
```bash
curl -X POST https://your-app.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"fibonacci": 7}'
```

**Prime Numbers:**
```bash
curl -X POST https://your-app.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"prime": [1,2,3,4,5,6,7,8,9,10]}'
```

**LCM:**
```bash
curl -X POST https://your-app.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"lcm": [12,15,20]}'
```

**HCF:**
```bash
curl -X POST https://your-app.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"hcf": [12,18,24]}'
```

**AI (Gemini):**
```bash
curl -X POST https://your-app.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"AI": "What is the capital of France?"}'
```

## ✅ Production Features

- ✅ **No Lombok** - All manual getters/setters/constructors
- ✅ **Docker Ready** - Multi-stage build for optimized image
- ✅ **CORS Enabled** - `@CrossOrigin(origins = "*")`
- ✅ **Global Exception Handling** - Strict error JSON format
- ✅ **Hardcoded Credentials** - Email and Gemini API key
- ✅ **RestClient** - For Gemini API integration
- ✅ **Health Check** - For monitoring and auto-restart

## 🔧 Local Development

### Without Docker

```bash
# Build
.\mvnw.cmd clean package -DskipTests

# Run
.\mvnw.cmd spring-boot:run
```

### With Docker

```bash
# Build image
docker build -t bfhl-api .

# Run container
docker run -p 8080:8080 bfhl-api
```

## 📦 Project Structure

```
.
├── Dockerfile                          # Docker configuration
├── pom.xml                             # Maven dependencies
├── src/main/java/com/qualifier/bfhl/
│   ├── BfhlApplication.java            # Main application
│   ├── controller/
│   │   └── BfhlController.java         # REST endpoints
│   ├── service/
│   │   └── BfhlService.java            # Business logic
│   └── dto/
│       ├── BfhlRequest.java            # Request DTO (manual code)
│       └── BfhlResponse.java           # Response DTO (manual code)
└── src/main/resources/
    └── application.properties          # Configuration
```

## 🎯 Deployment Checklist

- [x] Dockerfile created
- [x] No Lombok dependencies
- [x] Manual getters/setters/constructors
- [x] CORS enabled
- [x] Hardcoded credentials
- [x] Exception handling
- [x] Health check endpoint
- [x] Multi-stage Docker build
- [x] Port 8080 exposed

## 🔑 Credentials (Hardcoded)

- **Email:** jagpreet.27@chitkara.edu.in
- **Gemini API Key:** AIzaSyDiZ7NW7dtbuzOGP2YTXEWa6v0wPUKDYX8

---

**Ready for production deployment on Render! 🚀**
