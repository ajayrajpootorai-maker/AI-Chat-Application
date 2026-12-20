package com.example.chat;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.time.Duration;
import java.util.Scanner;

/**
 * Console-based AI chat application backed by a local Ollama LLM via LangChain4j.
 *
 * <p>Requires a running Ollama server (default: http://localhost:11434) with the
 * configured model pulled, e.g. {@code ollama pull llama3.2}.
 *
 * <p>Both settings can be overridden through environment variables:
 * <ul>
 *   <li>{@code OLLAMA_BASE_URL} – Ollama server URL</li>
 *   <li>{@code OLLAMA_MODEL} – model name to chat with</li>
 * </ul>
 */
public class AiChatApplication {

    public static void main(String[] args) {
        String baseUrl = System.getenv().getOrDefault("OLLAMA_BASE_URL", "http://localhost:11434");
        String modelName = System.getenv().getOrDefault("OLLAMA_MODEL", "llama3.2");

        ChatModel chatModel = OllamaChatModel.builder()
                .baseUrl(baseUrl)
                .modelName(modelName)
                .temperature(0.7)
                .timeout(Duration.ofMinutes(2))
                .build();

        ChatMemory memory = MessageWindowChatMemory.withMaxMessages(20);

        System.out.println("=== AI Chat (Ollama: " + modelName + ") ===");
        System.out.println("Type your question and press Enter. Type 'exit' to quit.\n");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("You: ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String question = scanner.nextLine().trim();

                if (question.isEmpty()) {
                    continue;
                }
                if (question.equalsIgnoreCase("exit")) {
                    System.out.println("Goodbye!");
                    break;
                }

                try {
                    memory.add(UserMessage.from(question));

                    ChatResponse response = chatModel.chat(
                            ChatRequest.builder().messages(memory.messages()).build());
                    AiMessage answer = response.aiMessage();

                    memory.add(answer);
                    System.out.println("AI: " + answer.text() + "\n");
                } catch (Exception e) {
                    System.out.println("Error contacting the LLM: " + e.getMessage());
                    System.out.println("Make sure Ollama is running and the model '"
                            + modelName + "' is pulled.\n");
                }
            }
        }
    }
}
