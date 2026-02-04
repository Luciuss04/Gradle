package com.josepperez.tema04Gradle;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.data.message.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        var modelA = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("NO_NECESARIO")
                .modelName("gemma:2b")
                .build();

        var modelB = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("NO_NECESARIO")
                .modelName("llama3.1:8b")
                .build();

        // Historiales independientes
        List<ChatMessage> historyA = new ArrayList<>();
        List<ChatMessage> historyB = new ArrayList<>();

        // Personalidades
        historyA.add(new SystemMessage("Eres un experto en física cuántica, muy técnico y preciso."));
        historyB.add(new SystemMessage("Eres un divulgador científico escéptico y crítico."));

        // Tema del debate
        String tema = "¿Es posible viajar en el tiempo según la física actual?";

        // IA A formula la pregunta
        historyA.add(new UserMessage("Formula una pregunta profunda sobre este tema: " + tema));
        AiMessage pregunta = modelA.chat(historyA).aiMessage();
        historyA.add(pregunta);

        System.out.println(" IA A (gemma:2b) pregunta:");
        System.out.println(pregunta.text());

        // IA B responde
        historyB.add(new UserMessage("Responde a esta pregunta de forma crítica: " + pregunta.text()));
        AiMessage respuestaB = modelB.chat(historyB).aiMessage();
        historyB.add(respuestaB);

        System.out.println(" IA B (llama3.1:8b) responde:");
        System.out.println(respuestaB.text());
    }
}
