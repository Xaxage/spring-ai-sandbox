package com.xaxage.springaisandbox.tools.datetime;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DateTimeController {
    private final ChatClient chatClient;

    public DateTimeController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/tools")
    private String tools() {

        return chatClient.prompt()
                .user("What is tomorrow's date?")
                .tools(new DateTimeTools()) // Without this the LLM has no idea about current time
                .call()
                .content();
    }
}
