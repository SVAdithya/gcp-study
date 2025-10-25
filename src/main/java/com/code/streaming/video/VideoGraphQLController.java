package com.code.streaming.video;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class VideoGraphQLController {

    private final VideoService videoService;

    public VideoGraphQLController(VideoService videoService) {
        this.videoService = videoService;
    }

    @QueryMapping
    public Video video(@Argument String title) {
        return videoService.getVideo(title);
    }
}
