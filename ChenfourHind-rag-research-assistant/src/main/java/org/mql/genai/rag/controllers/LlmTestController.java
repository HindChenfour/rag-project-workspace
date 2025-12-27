package org.mql.genai.rag.controllers;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/llm")
public class LlmTestController {

    private final ChatModel chatModel;

    public LlmTestController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping
    public String prompt() {
        Prompt prompt = new Prompt("Please tell me a joke about jazz");
        return chatModel
                .call(prompt)
                .getResult()
                .getOutput()
                .getContent();
    }
}
