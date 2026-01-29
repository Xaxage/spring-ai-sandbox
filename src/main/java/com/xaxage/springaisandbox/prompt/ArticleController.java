package com.xaxage.springaisandbox.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleController {
    private final ChatClient chatClient;

    public ArticleController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/articles/new")
    public String newArticle(@RequestParam(value = "topic", defaultValue = "Java Virtual Threads") String topic) {
        var systemInstructions = """
                Article should be around 300 words
                It should include references to popular movie/game figures to hook readers
                Write in a friendly manner
                Return ready to post and polished result
                """;

        return chatClient.prompt()
                .user(u -> {
                    u.text("Write me a blog article about {topic}");
                    u.param("topic", topic);
                })
                .system(systemInstructions)
                .call()
                .content();
    }
}
