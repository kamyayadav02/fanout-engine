# Software Engineer Intern Assignment

GitHub Repository:  
https://github.com/<kamyayadav02>/fanout-engine


This repository contains the implementation for **both Assignment 1 and Assignment 2**.

---

## Assignment 1

This assignment implements a durable fan-out workflow engine.

Features:
- CSV file ingestion (streaming)
- Data transformation (CSV → JSON, CSV → XML)
- Strategy pattern for transformers
- Orchestrated fan-out pipeline

---

## Assignment 2

This assignment extends the engine with multiple sinks.

Features:
- REST API Sink (mock)
- Message Queue Sink (mock)
- gRPC Sink (mock)
- Wide Column Database Sink (mock)
- Parallel dispatch to sinks
- Execution logs for observability

---

## How to Run

```bash
mvn clean package
mvn exec:java
