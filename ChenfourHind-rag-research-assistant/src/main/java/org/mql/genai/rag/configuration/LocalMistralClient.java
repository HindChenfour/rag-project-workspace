package org.mql.genai.rag.configuration;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Component;

@Component
public class LocalMistralClient {

    private ChatModel chatModel;

    public LocalMistralClient(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    /**
     * Envoie un prompt au modèle Mistral via Ollama local
     */
    public String predict(String promptText) {
        Prompt prompt = new Prompt(promptText);
        return chatModel
                .call(prompt)
                .getResult()
                .getOutput()
                .getContent();
    }
}
