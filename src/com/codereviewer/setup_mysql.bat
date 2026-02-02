@echo off
echo This will automatically request admin rights
echo.

REM Create VBS script to run as admin
echo Set UAC = CreateObject^("Shell.Application"^) > "%temp%\getadmin.vbs"
echo UAC.ShellExecute "cmd.exe", "/k cd /d ""C:\Program Files\MySQL\MySQL Server 8.0\bin"" && mysqld --install MySQL80 && net start MySQL80 && cd /d ""C:\Users\Gomathi\CodeReviewer"" && mysql -u root -e ""CREATE DATABASE code_reviewer_db;"" && mysql -u root code_reviewer_db < resources\database.sql", "", "runas", 1 >> "%temp%\getadmin.vbs"

start "%temp%\getadmin.vbs"
timeout /t 2
del "%temp%\getadmin.vbs"

echo Setup should be running in a new window...
pause