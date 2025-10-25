package com.code.streaming.video;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class VideoWebSocketHandler extends TextWebSocketHandler {

    private final VideoService videoService;
    private final ObjectMapper objectMapper;

    public VideoWebSocketHandler(VideoService videoService, ObjectMapper objectMapper) {
        this.videoService = videoService;
        this.objectMapper = objectMapper;
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String title = message.getPayload();
        Video video = videoService.getVideo(title);
        session.sendMessage(new TextMessage(objectMapper.writeValueAsString(video)));
    }
}
