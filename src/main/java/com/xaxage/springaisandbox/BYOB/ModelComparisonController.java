package com.xaxage.springaisandbox.BYOB;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ModelComparisonController {
    private final ChatClient chatClient;

    public ModelComparisonController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/models/unstuffed")
    public String unstuffed() {
        return chatClient.prompt()
                .user("Can you give me an up to date list of popular large language models and their current context windows?")
                .call()
                .content();
    }

    @GetMapping("/models/stuffed")
    public String stuffed() {
        return chatClient.prompt()
                .system(getMessageToStuff())
                .user("Can you give me an up to date list of popular large language models and their current context windows?")
                .call()
                .content();
    }

    private static String getMessageToStuff() {
        return """
                If you're asked about up to date language models and there context window here is some information to help you with your response: 
                [
                  {
                    "company": "OpenAI",
                    "model": "GPT-4o",
                    "context_window_size": 128000
                  },
                  {
                    "company": "OpenAI",
                    "model": "o1",
                    "context_window_size": 128000
                  },
                  {
                    "company": "Anthropic",
                    "model": "Claude 3.5 Sonnet",
                    "context_window_size": 200000
                  },
                  {
                    "company": "Google",
                    "model": "Gemini 2.0 Flash",
                    "context_window_size": 1000000
                  },
                  {
                    "company": "Google",
                    "model": "Gemini 2.0 Pro",
                    "context_window_size": 2000000
                  },
                  {
                    "company": "Meta AI",
                    "model": "Llama 3.1 405B",
                    "context_window_size": 128000
                  },
                  {
                    "company": "xAI",
                    "model": "Grok 3",
                    "context_window_size": 200000
                  },
                  {
                    "company": "Mistral AI",
                    "model": "Mistral Large 2",
                    "context_window_size": 128000
                  },
                  {
                    "company": "Alibaba Cloud",
                    "model": "Qwen 2.5 72B",
                    "context_window_size": 128000
                  },
                  {
                    "company": "DeepSeek",
                    "model": "DeepSeek R1",
                    "context_window_size": 128000
                  }
                ]
                """;
    }
}
