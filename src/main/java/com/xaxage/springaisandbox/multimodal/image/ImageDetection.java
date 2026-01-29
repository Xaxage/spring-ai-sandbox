package com.xaxage.springaisandbox.multimodal.image;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageDetection {
    private final ChatClient chatClient;

    @Value("classpath:images/city.jpg")
    Resource image;

    public ImageDetection(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/image-to-text")
    public String imageToText() {
        return chatClient.prompt()
                .user(u -> {
                    u.text("Can you please describe what you see in this image?");
                    u.media(MimeTypeUtils.IMAGE_JPEG, image);
                })
                .call()
                .content();
    }

}
