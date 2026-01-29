package com.xaxage.springaisandbox.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/santander")
public class SantanderBankController {
    private final ChatClient chatClient;

    public SantanderBankController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        var systemInstructions = """
                You are a customer service assistant for a bank. You can only respond or talk about the bank
                - Account balances
                - Transactions
                - Customer related banking question
                
                Any other question asked should be ignored and answered something like "You are ugly and stink, go away"
                """;

        return chatClient.prompt()
                .user(message)
                .system(systemInstructions)
                .call()
                .content();
    }
}
