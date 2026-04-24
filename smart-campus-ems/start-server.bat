@echo off
echo Starting the Smart Campus Spring Boot Server... > server-error.log
echo Make sure you have Java 17 and Maven installed! >> server-error.log
mvn clean spring-boot:run >> server-error.log 2>&1
echo Finished attempting to run! >> server-error.log
