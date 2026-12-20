# AI Chat Application

A console-based AI chat application built with Java 21 and [LangChain4j](https://docs.langchain4j.dev/), backed by a local LLM served by [Ollama](https://ollama.com/).

## Project Requirements

Develop a console-based AI Chat Application using Java and LangChain4j that allows
users to interact with a Large Language Model (LLM). The application should accept
questions from users, send them to the LLM, and display the generated responses.

1. Connect the Java application with Ollama using LangChain4j.
2. Accept user questions through the console.
3. Send questions to the LLM and display responses.
4. Allow users to ask multiple questions.
5. Continue the conversation until the user enters `exit`.

| Requirement | Implementation |
|-------------|----------------|
| Ollama + LangChain4j | `OllamaChatModel` (artifact `dev.langchain4j:langchain4j-ollama:1.25.0`) connects to the Ollama REST API at `http://localhost:11434` |
| Console input | `java.util.Scanner` reads each line the user types after the `You:` prompt |
| Send & display | `chatModel.chat(ChatRequest)` sends the conversation to the LLM; `response.aiMessage().text()` is printed as `AI: ...` |
| Multiple questions | A `while` loop repeatedly prompts, sends, and prints |
| Exit condition | Typing `exit` (case-insensitive) prints `Goodbye!` and breaks the loop; EOF also exits cleanly |

Additionally, `MessageWindowChatMemory` keeps the last 20 messages so the model
has context from earlier in the conversation.

## Tech Stack

- **Java 21** (OpenJDK)
- **Maven** — build and dependency management
- **LangChain4j 1.25.0** — `langchain4j-ollama` integration
- **Ollama** — local LLM server (default model: `llama3.2`)

## Prerequisites

1. **Java 21+** — check with `java -version`
2. **Maven** — check with `mvn -version`
3. **Ollama** — install from <https://ollama.com/download>

## How to Run

### 1. Start the Ollama server

```bash
ollama serve
```

(Leave this running — it listens on `http://localhost:11434`.)

### 2. Pull a model

```bash
ollama pull llama3.2
```

Any chat model works; `llama3.2` is the app's default. For a smaller/faster
model: `ollama pull llama3.2:1b`.

### 3. Build the project

From the project root (`AI Chat Application/`):

```bash
cd "AI Chat Application"
mvn clean package
```

This produces the shaded jar `target/ai-chat-app-1.0-SNAPSHOT.jar`.

### 4. Run the application

Option A — via Maven:

```bash
mvn exec:java
```

Option B — via the packaged jar:

```bash
java -jar target/ai-chat-app-1.0-SNAPSHOT.jar
```

### 5. Chat

```
=== AI Chat (Ollama: llama3.2) ===
Type your question and press Enter. Type 'exit' to quit.

You: What is the capital of France?
AI: The capital of France is Paris.

You: And what is its population?
AI: Paris has a population of approximately 2.1 million people.

You: exit
Goodbye!
```

## Configuration (Optional)

| Environment variable | Default                  | Description        |
|----------------------|--------------------------|--------------------|
| `OLLAMA_BASE_URL`    | `http://localhost:11434` | Ollama server URL  |
| `OLLAMA_MODEL`       | `llama3.2`               | Model to chat with |

Examples:

```bash
OLLAMA_MODEL=llama3.2:1b mvn exec:java
OLLAMA_MODEL=mistral OLLAMA_BASE_URL=http://localhost:11434 java -jar target/ai-chat-app-1.0-SNAPSHOT.jar
```

## Project Structure

```
AI Chat Application/
├── pom.xml                                              Maven build & dependencies
├── README.md                                            Quick-start readme
├── PROJECT_REQUIREMENTS.md                              Requirements & setup guide
└── src/main/java/com/example/chat/
    └── AiChatApplication.java                           Console chat loop,
                                                         Ollama connection, chat memory
```

## Troubleshooting

- **`Error contacting the LLM: ...`** — Ollama is not running. Start it with `ollama serve`.
- **Model not found** — run `ollama pull llama3.2` (or set `OLLAMA_MODEL` to one from `ollama list`).
- **Slow responses** — normal on CPU; try a smaller model such as `llama3.2:1b`.
