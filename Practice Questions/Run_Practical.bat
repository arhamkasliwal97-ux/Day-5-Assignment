@echo off
cd /d "%~dp0"
if not exist "lib\*.jar" (echo Copy mysql-connector-j-26.1.0.jar into lib first.& pause & exit /b 1)
if not exist out mkdir out
javac -cp ".;lib/*" -d out src\*.java
if errorlevel 1 (echo Compile failed.& pause & exit /b 1)
:menu
cls
echo ===== DAY 5 - SIX JDBC PRACTICALS =====
echo 1 Insert Student
echo 2 Display Students
echo 3 Update Student
echo 4 Delete Student
echo 5 CallableStatement
echo 6 ResultSetMetaData
echo 0 Exit
set /p choice=Select:
if "%choice%"=="1" java -cp "out;lib/*" InsertStudent
if "%choice%"=="2" java -cp "out;lib/*" DisplayStudent
if "%choice%"=="3" java -cp "out;lib/*" UpdateStudent
if "%choice%"=="4" java -cp "out;lib/*" DeleteStudent
if "%choice%"=="5" java -cp "out;lib/*" CallableDemo
if "%choice%"=="6" java -cp "out;lib/*" MetadataDemo
if "%choice%"=="0" exit /b
echo.
pause
goto menu
