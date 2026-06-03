# AI Banking Support Platform

AI Banking Support Platform is a demo backend application that shows how to integrate AI into a realistic banking support workflow using Java, Spring Boot, Spring AI, PostgreSQL, pgvector, and LLM tool calling.

The project is not just a simple chatbot. The goal is to demonstrate how an AI assistant can work with backend services, retrieve real domain data, explain declined transactions, and store audit logs for AI interactions.

## Main Idea

A banking support agent can ask a question such as:

```text
Why was transaction TX-1001 declined?
```

The platform sends the question to an LLM through Spring AI. If transaction data is required, the AI assistant can use Java tool calling to retrieve transaction details from the backend instead of inventing data.

Example response:

```text
Transaction TX-1001 was declined because the fraud score was high. The support agent should verify whether the customer recognizes the transaction and escalate it to fraud review if needed.
```

## Current Features

- Spring Boot REST API
- Spring AI `ChatClient` integration
- OpenAI-compatible LLM configuration
- Java tool calling with Spring AI
- PostgreSQL database integration
- AI audit logging
- Docker Compose for local PostgreSQL with pgvector
- Testcontainers setup for integration testing

## Planned Features

- RAG over internal banking policy documents
- Document ingestion and chunking
- Embeddings generation
- Semantic search with PostgreSQL + pgvector
- Support ticket generation
- Kafka event publishing
- Rate limiting
- Authentication and authorization
- Observability with Spring Boot Actuator, Micrometer, Prometheus, and Grafana
- Structured AI responses
- Better error handling for LLM and tool calls

## Tech Stack

- Java 21
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5
- Gradle
- PostgreSQL
- pgvector
- Docker Compose
- JPA / Hibernate
- Testcontainers

## Architecture Overview

```text
Client
  |
  v
Spring Boot REST API
  |
  v
BankingChatService
  |
  v
Spring AI ChatClient
  |
  +--> LLM Provider
  |
  +--> TransactionTools
           |
           v
       TransactionService
           |
           v
       PostgreSQL

AuditService stores AI interactions in PostgreSQL.
```

## Main API

### Ask AI Banking Support Assistant

```http
POST /api/ai/support/chat
Content-Type: application/json
```

Request body:

```json
{
  "customerId": "CUST-1001",
  "message": "Why was transaction TX-1001 declined?"
}
```

Response body:

```json
{
  "answer": "Transaction TX-1001 was declined because the fraud score was high...",
  "intent": "EXPLAIN_DECLINED_TRANSACTION",
  "nextSteps": [
    "Verify customer identity before sharing transaction details.",
    "Check whether the customer recognizes the transaction.",
    "Escalate to fraud review if the customer reports suspicious activity."
  ]
}
```

## Demo Data

```text
Transaction ID: TX-1001
Customer ID: CUST-1001
Amount: 1250.00 USD
Merchant: Amazon Marketplace
Status: DECLINED
Decline reason: HIGH_FRAUD_SCORE
Fraud score: 91
```

```text
Transaction ID: TX-1002
Customer ID: CUST-1001
Amount: 45.99 USD
Merchant: Spotify
Status: APPROVED
Decline reason: NONE
Fraud score: 12
```

The data is synthetic and should be used only for local development and demo purposes.

## Prerequisites

Before running the project, make sure you have:

- Java 21
- Docker and Docker Compose
- An OpenAI API key or another OpenAI-compatible provider key

## Environment Variables

The application expects the OpenAI API key to be provided as an environment variable:

```bash
export OPENAI_API_KEY=your_openai_api_key_here
```

Do not hardcode real API keys in `application.yaml`.

Recommended `.env.example`:

```env
OPENAI_API_KEY=your_openai_api_key_here

POSTGRES_DB=ai_banking
POSTGRES_USER=ai_banking
POSTGRES_PASSWORD=ai_banking
POSTGRES_URL=jdbc:postgresql://localhost:5432/ai_banking
```

## Running Locally

### 1. Start PostgreSQL with pgvector

```bash
docker compose up -d
```

### 2. Set OpenAI API key

```bash
export OPENAI_API_KEY=your_openai_api_key_here
```

### 3. Run the application

```bash
./gradlew bootRun
```

The application will start on:

```text
http://localhost:8080
```

## Example Request

```bash
curl -X POST http://localhost:8080/api/ai/support/chat \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUST-1001",
    "message": "Why was transaction TX-1001 declined?"
  }'
```

## How Tool Calling Works

The project uses Spring AI tool calling to let the LLM call backend methods in a controlled way.

Example tool:

```java
@Tool(description = "Find banking transaction details by transaction id")
public Transaction findTransactionById(String transactionId) {
    return transactionService.findTransactionById(transactionId);
}
```

The assistant is instructed not to invent transaction data. If it needs transaction details, it should use the available Java tools.

## Audit Logging

Each AI interaction is saved into the database through `AiAuditService`.

The audit log stores:

- Customer ID
- User message
- AI answer
- Creation timestamp

This is important for enterprise-style AI systems because AI-generated responses should be traceable.

## Security Notes

This is a demo project. Do not use real banking data.

Before publishing or deploying the project:

- Do not commit real API keys
- Do not commit `.env` files
- Do not commit private certificates or keys
- Do not use real customer data
- Do not use real transaction data
- Keep `OPENAI_API_KEY` in environment variables
- Rotate the API key immediately if it was accidentally committed
- Add authentication before exposing the API publicly
- Add rate limiting before allowing external users
- Add request size limits for AI prompts

## Roadmap

### Phase 1: Basic AI Support Assistant

- REST API
- Spring AI ChatClient
- Transaction tool calling
- Audit logging
- Demo transaction data

### Phase 2: RAG over Banking Policies

- Policy document upload
- Text splitting and chunking
- Embedding generation
- PostgreSQL + pgvector storage
- Semantic search
- Context-aware answers

### Phase 3: Enterprise Features

- Kafka events
- Support ticket generation
- Authentication and authorization
- Rate limiting
- Structured JSON responses
- Observability
- Integration tests

## Disclaimer

This project is for educational and portfolio purposes only. It uses synthetic demo data and should not be connected to real banking systems without proper security, compliance, monitoring, and production hardening.
