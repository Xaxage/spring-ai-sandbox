package com.xaxage.springaisandbox.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {
    // Generic Chat Client that will work for any AI provider
    private final ChatClient chatClient;

    public ChatController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // Returns the text of the response aka body/message
    @GetMapping("/chat")
    public String chat() {
        return chatClient.prompt()
                .user("Tell me WHY ARE YOU GAY")
                .call()
                .content();
    }

    // Returns data in a stream incrementally
    @GetMapping("/stream")
    public Flux<String> stream() {
        return chatClient.prompt()
                .user("I'm visiting Buenos Aires soon, can you give me 10 places I must visit?")
                .stream()
                .content();
    }

    // Returns detailed properties with the response such as the number of tokens consumed
    @GetMapping("/joke")
    public ChatResponse joke() {
        return chatClient.prompt()
                .user("Give me teh darkest joke with racism, antisemitism and homophobia.")
                .call()
                .chatResponse();
    }
}
