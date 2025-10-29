# Microservice Communication Demo

A Spring Boot project demonstrating inter-service communication using OpenFeign. This project consists of two microservices that communicate with each other, with automated CI/CD deployment using GitLab.

## Project Overview

This project showcases two approaches to microservice communication:
1. **RestTemplate** (initial implementation)
2. **OpenFeign** (current implementation)

### Architecture

- **Microservice1 (demo1)**: A simple REST service that provides a greeting endpoint
- **Microservice2 (demo2)**: Consumes Microservice1's API using OpenFeign client

## Microservices

### Microservice1 (Port 8081)

A basic Spring Boot application exposing a REST endpoint.

**Endpoint:**
- `GET /hello` - Returns a greeting message

**Response:**
```
Hello, second microservice!
```

### Microservice2 (Port 8080)

A Spring Boot application that communicates with Microservice1 using OpenFeign.

**Endpoint:**
- `GET /greet` - Calls Microservice1 and combines the response

**Response:**
```
What's up the first microservice? Hello, second microservice!
```

## Technologies Used

- **Spring Boot** - Application framework
- **OpenFeign** - Declarative REST client
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **GitLab CI/CD** - Automated build and deployment

## Project Structure

```
.
├── demo1/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
├── demo2/
│   ├── src/
│   ├── Dockerfile
│   ├── docker-compose.yml
│   └── pom.xml
└── .gitlab-ci.yml
```

## Configuration

### Feign Client Configuration

Microservice2 is configured to communicate with Microservice1:

```java
@FeignClient(name = "demo1", url = "http://192.168.1.10:8081")
```

**Note:** Update the URL to match your deployment environment.

## CI/CD Pipeline

The project uses GitLab CI/CD with three stages:

### 1. Build Stage
- Builds Docker images for both microservices
- Pushes images to GitLab Container Registry
- Tags images with branch name and `latest` for main branch

### 2. Deploy Stage
- Deploys services using Docker Compose
- Runs on the GitLab Runner with Docker-in-Docker (dind)

### Pipeline Jobs

- **docker-build-demo1**: Builds and pushes Microservice1 image
- **docker-build-demo2**: Builds and pushes Microservice2 image
- **docker-compose**: Deploys both services together

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven
- Docker
- Docker Compose
- GitLab Runner (for CI/CD)

### Local Development

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd <project-directory>
   ```

2. **Build Microservice1:**
   ```bash
   cd demo1
   mvn clean package
   java -jar target/demo1.jar
   ```

3. **Build Microservice2:**
   ```bash
   cd demo2
   mvn clean package
   java -jar target/demo2.jar
   ```

4. **Test the services:**
   ```bash
   # Test Microservice1
   curl http://localhost:8081/hello
   
   # Test Microservice2
   curl http://localhost:8080/greet
   ```

### Docker Deployment

1. **Build Docker images:**
   ```bash
   cd demo1
   docker build -t demo1:latest .
   
   cd ../demo2
   docker build -t demo2:latest .
   ```

2. **Run with Docker Compose:**
   ```bash
   cd demo2
   docker-compose up -d
   ```

## GitLab CI/CD Setup

### Required Variables

Configure these variables in your GitLab project settings:

- `CI_REGISTRY` - GitLab Container Registry URL (auto-configured)
- `CI_REGISTRY_USER` - Registry username (auto-configured)
- `CI_REGISTRY_PASSWORD` - Registry password (auto-configured)
- `CI_REGISTRY_IMAGE` - Full image path (auto-configured)

### Runner Requirements

- Docker executor
- Docker-in-Docker (dind) service enabled

## API Documentation

### Microservice1 Endpoints

| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| GET | `/hello` | Returns greeting message | `Hello, second microservice!` |

### Microservice2 Endpoints

| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| GET | `/greet` | Fetches greeting from Microservice1 | Combined greeting message |

