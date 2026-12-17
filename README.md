# Distributed Job Scheduler

A backend application built with Java and Spring Boot that schedules, queues, and executes background jobs asynchronously using RabbitMQ and PostgreSQL.

The project explores distributed job processing, asynchronous communication, retry mechanisms, failure handling, and containerized deployment using Docker.

## Architecture

```text
                  Client
                    |
                    v
              Spring Boot API
                    |
                    v
                PostgreSQL
                    |
                    v
              Job Scheduler
                    |
                    v
               Job Producer
                    |
                    v
              RabbitMQ Exchange
                    |
                    v
                Job Queue
                    |
                    v
                Job Worker
                    |
              +-----+-----+
              |           |
              v           v
          Completed    Failed Jobs
                           |
                           v
                    Dead Letter Queue
```

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Database:** PostgreSQL
- **Message Broker:** RabbitMQ
- **Containerization:** Docker
- **Orchestration:** Docker Compose
- **Version Control:** Git and GitHub

## Features

- REST APIs for job creation and management.
- Job scheduling using Spring's `@Scheduled`.
- Persistent job storage using PostgreSQL.
- Asynchronous job processing through RabbitMQ.
- Support for multiple job types.
- Background job execution using message consumers.
- Automatic retries for failed jobs (up to 3 retries).
- Dead Letter Queue (DLQ) for jobs that exceed retry limits.
- Multiple worker instances for distributed processing.
- Basic idempotency check to skip already completed jobs.
- Dockerized application and infrastructure.
- Persistent PostgreSQL storage using Docker volumes.

## Job Types

| Type | Description |
|---|---|
| `LOG_MESSAGE` | Logs a message to the application console. |
| `DELAY_TASK` | Executes a delay task using the provided duration. |

## Job Lifecycle

```text
PENDING
   |
   v
QUEUED
   |
   v
PROCESSING
   |
   +-------> COMPLETED
   |
   +-------> FAILED
                 |
                 v
           Dead Letter Queue
```

Failed jobs are retried up to three times before being marked as failed and routed to the Dead Letter Queue.

## REST API

Base URL:

```text
http://localhost:8081/api/jobs
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/jobs` | Create a job |
| GET | `/api/jobs` | Retrieve all jobs |
| GET | `/api/jobs/id/{id}` | Retrieve a job by ID |
| GET | `/api/jobs/status/{status}` | Filter jobs by status |
| GET | `/api/jobs/type/{type}` | Filter jobs by type |
| GET | `/api/jobs/name/{name}` | Filter jobs by name |
| DELETE | `/api/jobs` | Delete all jobs |

### Example Job Request

```json
{
  "name": "Welcome Message",
  "payload": "Hello from the Job Scheduler!",
  "scheduledAt": "2026-12-18T10:00:00Z",
  "type": "LOG_MESSAGE"
}
```

## Running with Docker Compose

### Prerequisites

- Docker Engine
- Docker Compose

### 1. Clone the repository

```bash
git clone https://github.com/abdulwalidal/distributed-job-scheduler.git
cd distributed-job-scheduler
```

### 2. Configure environment variables

Set your database and RabbitMQ passwords:

```bash
export DB_PASSWORD='your_database_password'
export RABBITMQ_PASSWORD='your_rabbitmq_password'
```

### 3. Start the application

```bash
sudo --preserve-env=DB_PASSWORD,RABBITMQ_PASSWORD docker compose up -d
```

Docker Compose starts:

- Spring Boot application
- PostgreSQL
- RabbitMQ

### 4. Access the services

| Service | Address |
|---|---|
| Job Scheduler API | http://localhost:8081/api/jobs |
| RabbitMQ Management | http://localhost:15672 |
| PostgreSQL | localhost:5432 |

### 5. Stop the application

```bash
sudo --preserve-env=DB_PASSWORD,RABBITMQ_PASSWORD docker compose down
```

The PostgreSQL data volume is preserved when containers are stopped and removed.

## Running Locally

### Prerequisites

- Java 21
- Maven
- PostgreSQL
- RabbitMQ

Configure the database and RabbitMQ connection details in `application.properties`, then set the required environment variables.

Build the application:

```bash
./mvnw clean package
```

Run the application:

```bash
java -jar target/job-service-0.0.1-SNAPSHOT.jar
```

## Project Structure

```text
job-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/jobscheduler/jobservice/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── enums/
│   │   │       ├── producer/
│   │   │       ├── repository/
│   │   │       ├── scheduler/
│   │   │       ├── service/
│   │   │       └── worker/
│   │   └── resources/
│   └── test/
├── Dockerfile
├── compose.yaml
├── pom.xml
└── README.md
```

## Learning Objectives

This project was developed to understand:

- Spring Boot backend development.
- REST API design.
- Database integration with PostgreSQL.
- Asynchronous messaging with RabbitMQ.
- Background job scheduling and execution.
- Retry and failure-handling mechanisms.
- Basic distributed worker architecture.
- Docker containerization and orchestration.

## Future Improvements

- Authentication and authorization.
- Improved monitoring and observability.
- Frontend dashboard for job management.
- CI/CD automation.
- Cloud deployment.

## Author

**Abdul Wali Dal**

GitHub: [@abdulwalidal](https://github.com/abdulwalidal)
