# Cisco User Device Service Application

Spring Boot REST service for managing users, their devices, and each user's preferred device(my assumption as per the assessment).
The project uses Maven, Java 17, Spring Data JPA, and a persistent H2 database.

I have used the hexagonal design pattern (also known as Ports and Adapters).
The design places application behavior at the center and connects external technologies—such as REST, Spring Data JPA, H2, and logging—through interfaces and adapters.


## Prerequisites

- Java 17 or newer
- Apache Maven compatible to java 17
- Port `8081` available to run the application, change it as per your need

## Database and Notification

- Used H2 file based DB (it can be changed to any other DB)
- For async publish of events, I have used the simple looging mechanism (due to timeboxed), it can be furter extended to any Kafka based mechanism

## Git commands
- git clone https://github.com/dhruvjis/app-cisco-user-device-service.git

Reload maven project and download the dependencies.

## Maven Commands
- mvn clean package

## Start the application
- mvn spring-boot:run or run the AppCiscoUserDeviceServiceApplication class

## DB Check
- http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:file:./data/app_cisco_user_devices_db`
- User name: `sa`
- Password:
- check if two tables are created and verify the data after running the APIs below

## APIs to test using Postman
- Create a user - http://localhost:8081/api/v1/users Methos = POST
- List users - http://localhost:8081/api/v1/users Method = GET
- Delete user - http://localhost:8081/api/v1/users/$($user.id) Method = DELETE

- Add device to user - http://localhost:8081/api/v1/users/$($user.id)/devices Method = POST
- List user devices - http://localhost:8081/api/v1/users/$($user.id)/devices Method = GET
- Preferred Device - http://localhost:8081/api/v1/users/$($user.id)/preferred-device Method = PUT
- Delete device - http://localhost:8081/api/v1/users/$($user.id)/devices/$($device.id) Method = DELETE