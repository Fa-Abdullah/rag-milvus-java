# RAG System in Java with OpenRouter, OpenAI & Milvus

A Java-based Retrieval-Augmented Generation (RAG) project that combines document retrieval with Large Language Models to answer questions based on external knowledge.

## Project Overview

This project implements a simple RAG pipeline where:

1. A document is loaded from a text file.
2. Relevant context is retrieved from the document.
3. The retrieved context is sent to an AI model.
4. The model generates an answer based on the provided information.

## Features

- Document-based question answering
- Retrieval-Augmented Generation (RAG) workflow
- Integration with OpenRouter API
- Integration with OpenAI API
- Java implementation using Maven
- Docker setup for Milvus environment
- Modular project structure

## Technologies

- Java 17
- Maven
- LangChain4j
- OpenRouter API
- OpenAI API
- Milvus
- Docker

## Architecture

```
User Question
      |
      v
RAG Engine
      |
      v
Document Retrieval
      |
      v
Relevant Context
      |
      v
LLM Provider
(OpenRouter / OpenAI)
      |
      v
Generated Answer
```

## Project Structure

```
rag-milvus-java
│
├── src/main/java
│   ├── App.java
│   ├── RagEngine.java
│   ├── Document.java
│   ├── OpenRouterService.java
│   ├── OpenAIService.java
│   └── MilvusService.java
│
├── enviroment.txt
├── docker-compose.yml
├── pom.xml
└── README.md
```

## How It Works

### Document Loading

The system reads knowledge from a text document using the `Document` class.

### Retrieval

The `RagEngine` searches the document and extracts the most relevant information related to the user's question.

### Generation

The retrieved context is provided to an LLM through OpenRouter or OpenAI to generate the final response.

## Setup

### Clone the Repository

```bash
git clone <repository-url>
cd rag-milvus-java
```

### Configure API Key

Set your API key as an environment variable:

```
OPENROUTER_API_KEY=your_api_key
```

### Run Milvus Environment

Start Milvus using Docker:

```bash
docker compose up -d
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn exec:java
```

## Example

```
Ask your question:
What causes climate change?
```

The system retrieves the related context and generates an AI-powered answer.

## Future Improvements

- Add embedding generation
- Implement semantic vector search
- Connect retrieval directly with Milvus vector database
- Support multiple document formats
- Add conversational memory

## License

This project is created for learning and experimentation with RAG and LLM applications.
