# Apache Camel POC with Spring Boot

## Overview

This project is a Proof of Concept (POC) for learning and exploring **Apache Camel** integration patterns with **Spring Boot**.

It demonstrates how Apache Camel can be used to build integration workflows, process files, handle routing, and manage errors.

## Technology Stack

- Java 21
- Spring Boot 4.2.1
- Apache Camel 4.22.0
- Maven
- Git and GitHub

## Project Structure

```text
camel-poc/
├── docs/                 # Apache Camel configuration reference
├── error/                # Error or failed files
├── input/                # Input files for processing
├── output/               # Successfully processed files
├── src/
│   ├── main/
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Key Areas

- Apache Camel route configuration
- File-based integration
- Message routing and processing
- Error handling
- Camel configuration using application.properties
- Spring Boot integration

## Running the Application

### Prerequisites

- Java 21 or later
- Maven (optional, as Maven Wrapper is included)

### Run using Maven Wrapper

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw spring-boot:run
```

## Documentation

Refer to the `docs/` folder for the Apache Camel 4.22.0 configuration reference, including important runtime, route controller, component, and data format properties.

## Purpose

This repository is maintained as a learning and experimentation project to understand Apache Camel concepts and enterprise integration patterns with Spring Boot.

---

**Status:** Learning / Proof of Concept  
**Java:** 21  
**Apache Camel:** 4.22.0