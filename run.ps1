# BFHL API - PowerShell Setup and Run Script

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "BFHL API - Setup and Run Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
try {
    $javaVersion = java -version 2>&1
    Write-Host "✓ Java is installed:" -ForegroundColor Green
    Write-Host $javaVersion[0] -ForegroundColor Gray
    Write-Host ""
} catch {
    Write-Host "✗ ERROR: Java is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Java 17 from: https://adoptium.net/" -ForegroundColor Yellow
    exit 1
}

# Check if Maven is installed
try {
    mvn -version | Out-Null
    Write-Host "✓ Maven is installed. Running application..." -ForegroundColor Green
    Write-Host ""
    mvn clean spring-boot:run
} catch {
    Write-Host "⚠ Maven is not installed. Trying Maven Wrapper..." -ForegroundColor Yellow
    Write-Host ""
    
    if (Test-Path "mvnw.cmd") {
        Write-Host "✓ Maven Wrapper found. Running application..." -ForegroundColor Green
        Write-Host ""
        .\mvnw.cmd clean spring-boot:run
    } else {
        Write-Host "✗ ERROR: Maven Wrapper not found." -ForegroundColor Red
        Write-Host ""
        Write-Host "Option 1: Install Maven" -ForegroundColor Yellow
        Write-Host "  Download from: https://maven.apache.org/download.cgi" -ForegroundColor Gray
        Write-Host "  Or use Chocolatey: choco install maven" -ForegroundColor Gray
        Write-Host ""
        Write-Host "Option 2: Download Maven Wrapper" -ForegroundColor Yellow
        Write-Host "  Run: Invoke-WebRequest -Uri 'https://github.com/spring-projects/spring-petclinic/raw/main/mvnw.cmd' -OutFile 'mvnw.cmd'" -ForegroundColor Gray
        Write-Host ""
        exit 1
    }
}
