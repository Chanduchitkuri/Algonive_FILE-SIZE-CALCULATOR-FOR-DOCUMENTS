@echo off
echo File Size Calculator for Documents
echo ==================================
echo.
echo Compiling Java application...
javac FileSizeCalculator.java
if %errorlevel% neq 0 (
    echo Compilation failed! Please check your Java installation.
    pause
    exit /b 1
)
echo.
echo Compilation successful!
echo.
echo Starting the application...
echo.
java -cp . FileSizeCalculator
pause
