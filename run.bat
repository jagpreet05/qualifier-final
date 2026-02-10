@echo off
echo ========================================
echo BFHL API - Setup and Run Script
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 from: https://adoptium.net/
    pause
    exit /b 1
)

echo Java is installed. Checking version...
java -version
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Maven is not installed. Using Maven Wrapper...
    
    REM Try to run with Maven Wrapper
    if exist mvnw.cmd (
        echo Running with Maven Wrapper...
        call mvnw.cmd clean spring-boot:run
    ) else (
        echo ERROR: Maven Wrapper not found.
        echo.
        echo Please install Maven from: https://maven.apache.org/download.cgi
        echo Or download the project from Spring Initializr with Maven Wrapper.
        echo.
        pause
        exit /b 1
    )
) else (
    echo Maven is installed. Running application...
    mvn clean spring-boot:run
)

pause
