@echo off
cls
echo Running Hospital Management System...
javac -cp ".;sqlite-jdbc.jar" src\*.java
java -cp ".;sqlite-jdbc.jar;src" Main
pause
