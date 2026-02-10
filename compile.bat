@echo off
REM Simple script to compile and run Spring Boot application without Maven

echo ========================================
echo BFHL API - Direct Java Compilation
echo ========================================
echo.

REM Create output directory
if not exist "bin" mkdir bin

echo Downloading Spring Boot dependencies...
echo This requires Maven. Please install Maven first.
echo.
echo Alternative: Use an IDE like IntelliJ IDEA or Eclipse
echo 1. Open the project folder in your IDE
echo 2. Let the IDE download dependencies automatically
echo 3. Run BfhlApplication.java
echo.
pause
