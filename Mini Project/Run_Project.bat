@echo off
cd /d "%~dp0"
if not exist "lib\*.jar" (echo Copy mysql-connector-j-26.1.0.jar into lib first.& pause & exit /b 1)
if not exist out mkdir out
javac -cp ".;lib/*" -d out src\*.java
if errorlevel 1 (echo Compile failed.& pause & exit /b 1)
java -cp "out;lib/*" StudentDB
pause
