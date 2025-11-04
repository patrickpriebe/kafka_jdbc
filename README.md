# Real-time Monitoring System based on CDC (Change Data Capture)

This project is a real-time monitoring system that captures changes in a PostgreSQL database using Debezium, processes them with Spring Boot and Kafka, and generates event notifications for integration with third-party systems.

## Architecture

The architecture of this system consists of the following components:

- **PostgreSQL**: The source database that is being monitored for changes.
- **Debezium**: A CDC platform that captures row-level changes in the database and sends them to Kafka.
- **Kafka**: A distributed streaming platform that acts as a message broker for the change events.
- **Spring Boot Application**: A Kafka consumer that processes the change events, transforms them into a standardized notification format, and sends them to another Kafka topic.

## How it Works

1. **Change Data Capture**: Debezium is configured to monitor a specific table in the PostgreSQL database. When a change (INSERT, UPDATE, or DELETE) occurs in this table, Debezium captures the change and creates a detailed message containing the old and new state of the data.

2. **Event Streaming**: The change event message is sent to a Kafka topic. This topic acts as a buffer and allows multiple consumers to process the same event independently.

3. **Event Processing**: The Spring Boot application is a Kafka consumer that listens to the change event topic. When a new message arrives, the application parses it, extracts the relevant information, and transforms it into a `NotificacaoFardoDTO` object.

4. **Notification Generation**: The `NotificacaoFardoDTO` object contains the type of operation (INSERT, UPDATE, or DELETE) and the `cartela` of the affected row. This object is then sent to a separate Kafka topic called `notificacoes`.

5. **Third-Party Integration**: Other systems can subscribe to the `notificacoes` topic to receive real-time updates about the changes happening in the PostgreSQL database. This allows for seamless integration with other microservices or external systems.

## How to Run

1. **Start the infrastructure**: Use the `docker-compose.yml` file to start the necessary services, including PostgreSQL, Kafka, Zookeeper, and Debezium Connect:
   ```bash
   docker-compose up -d
   ```

2. **Configure the Debezium Connector**: Use the `postgres-connector.json` file to configure the Debezium connector for PostgreSQL. This file specifies the database connection details, the table to monitor, and the Kafka topic to send the change events to.

3. **Run the Spring Boot Application**: You can run the Spring Boot application from your favorite IDE or by building a JAR file and running it from the command line:
   ```bash
   ./mvnw spring-boot:run
   ```
