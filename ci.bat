@echo off
rem Складання та тестування проєкту (Windows). Викликається з GitHub Actions.
cd /d "%~dp0"

call mvn -B -ntp verify
if errorlevel 1 exit /b 1
java -jar target\hello.jar
if errorlevel 1 exit /b 1
