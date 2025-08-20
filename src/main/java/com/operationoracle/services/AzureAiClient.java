package com.operationoracle.services;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.http.ContentType;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class AzureAiClient {
    private static final String API_URL = "https://apim-aoai-eas-dev02.azure-api.net/ted-auseas/openai/deployments/gpt4o/chat/completions?api-version=2024-05-01-preview";
    private static final String API_KEY = "34fceab3dd384d3789a6fc1a0ce75073";

    private final CloseableHttpClient httpClient;
    private final Gson gson;

    public AzureAiClient() {
        this.httpClient = HttpClients.createDefault();
        this.gson = new Gson();
    }

    public String getBaziPillars(LocalDateTime dateTimeOfBirth) throws IOException {
        String formattedDateTime = dateTimeOfBirth.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String prompt = "Convert this birth info to BaZi: " + formattedDateTime;

        String jsonPayload = buildJsonPayload(prompt);
        String jsonResponse = sendPostRequest(jsonPayload);

        return parseContentFromResponse(jsonResponse);
    }

    public String getFortuneInterpretation(String poem, List<String> interests, String language) throws IOException {
        String interestsString = String.join(", ", interests);
        String prompt = String.format("Interpret this poem '%s' for the following interests: %s. Provide the interpretation in %s.",
                poem, interestsString, language);

        String jsonPayload = buildJsonPayload(prompt);
        String jsonResponse = sendPostRequest(jsonPayload);

        return parseContentFromResponse(jsonResponse);
    }

    private String buildJsonPayload(String prompt) {
        JsonObject userMessage = new JsonObject();
        userMessage.addProperty("role", "user");
        userMessage.addProperty("content", prompt);

        JsonArray messages = new JsonArray();
        messages.add(userMessage);

        JsonObject payload = new JsonObject();
        payload.addProperty("model", "gpt-4o");
        payload.add("messages", messages);

        return gson.toJson(payload);
    }

    private String sendPostRequest(String jsonPayload) throws IOException {
        HttpPost postRequest = new HttpPost(API_URL);
        postRequest.setHeader("api-key", API_KEY);
        postRequest.setHeader("Content-Type", "application/json");
        postRequest.setEntity(new StringEntity(jsonPayload, ContentType.APPLICATION_JSON));

        try (var response = httpClient.execute(postRequest)) {
            return EntityUtils.toString(response.getEntity());
        } catch (ParseException e) {
            System.out.println("Error parsing response: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private String parseContentFromResponse(String jsonResponse) {
        JsonObject responseObject = gson.fromJson(jsonResponse, JsonObject.class);
        JsonArray choices = responseObject.getAsJsonArray("choices");
        if (choices != null && !choices.isJsonNull() && !choices.isEmpty()) {
            JsonObject firstChoice = choices.get(0).getAsJsonObject();
            JsonObject message = firstChoice.getAsJsonObject("message");
            if (message != null && message.has("content")) {
                return message.get("content").getAsString();
            }
        }
        return "Error: Could not parse AI response.";
    }
}