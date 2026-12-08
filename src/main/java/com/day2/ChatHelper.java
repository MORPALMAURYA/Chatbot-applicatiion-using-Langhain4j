package com.day2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

import static dev.langchain4j.model.embedding.request.EmbeddingRequestParameters.MODEL_NAME;

public class ChatHelper {

    public static String BASE_URL="http://localhost:11434";
    public static String MODEL_NAME="qwen2.5";

    public static String getResponse(String input){

        ChatModel chatModel = OllamaChatModel.builder()
                .baseUrl(BASE_URL)
                .modelName(MODEL_NAME)
                .temperature(0.7)
                .build();

        return chatModel.chat(input);

    }
}
