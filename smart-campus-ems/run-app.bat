@echo off
SET "JAVA_HOME=C:\java 17"
SET "PATH=%JAVA_HOME%\bin;%PATH%"
echo --- Diagnostic Check --- > startup.log
java -version >> startup.log 2>&1
mvn -v >> startup.log 2>&1
echo ----------------------- >> startup.log
echo Starting Smart Campus EMS on http://localhost:8085 ... >> startup.log
echo Performing clean build first... >> startup.log
mvn clean spring-boot:run >> startup.log 2>&1
pause
