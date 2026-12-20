# AI Chat Application

A console-based AI chat application built with Java 21 and [LangChain4j](https://docs.langchain4j.dev/), backed by a local LLM served by [Ollama](https://ollama.com/).

## Prerequisites

- Java 21+ and Maven
- [Ollama](https://ollama.com/download) installed and running

## Setup

1. Start Ollama (it listens on `http://localhost:11434` by default):

   ```bash
   ollama serve
   ```

2. Pull a model (default used by the app is `llama3.2`):

   ```bash
   ollama pull llama3.2
   ```

## Run

With Maven:

```bash
mvn compile exec:java
```

Or build the standalone jar and run it:

```bash
mvn package
java -jar target/ai-chat-app-1.0-SNAPSHOT.jar
```

## Usage

```
=== AI Chat (Ollama: llama3.2) ===
Type your question and press Enter. Type 'exit' to quit.

You: What is the capital of France?
AI: The capital of France is Paris.

You: exit
Goodbye!
```

The app keeps the last 20 messages in memory, so the model can reference earlier parts of the conversation.

## Configuration

| Environment variable | Default                   | Description          |
| -------------------- | ------------------------- | -------------------- |
| `OLLAMA_BASE_URL`    | `http://localhost:11434`  | Ollama server URL    |
| `OLLAMA_MODEL`       | `llama3.2`                | Model to chat with   |

Example: `OLLAMA_MODEL=mistral java -jar target/ai-chat-app-1.0-SNAPSHOT.jar`

## Project structure

```
pom.xml                                               Maven build (langchain4j-ollama 1.25.0)
src/main/java/com/example/chat/AiChatApplication.java  Chat loop, Ollama connection, memory
```
