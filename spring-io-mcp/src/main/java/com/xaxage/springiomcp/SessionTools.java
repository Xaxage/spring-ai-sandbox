package com.xaxage.springiomcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.asm.TypeReference;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class SessionTools {
    private static final Logger logger = LoggerFactory.getLogger(SessionTools.class);
    private List<Session> sessions = new ArrayList<Session>();
    private final ObjectMapper objectMapper;

    public SessionTools(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Tool(name = "spring-io-sessions", description = "Load sessions from Spring I/O conference)")
    public List<Session> findSessions() {
        return sessions;
    }

    @PostConstruct
    public void init() {
        logger.info("Loading Spring I/O conference sessions");
        try (InputStream inputStream = TypeReference.class.getResourceAsStream("/sessions.json")) {
            var conference = objectMapper.readValue(inputStream, Conference.class);
            this.sessions = conference.sessions();
        } catch (IOException ex) {
            throw new RuntimeException("Failed to read sessions from the JSON");
        }

    }
}
