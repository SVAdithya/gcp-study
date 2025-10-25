package com.code.streaming.video;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/rest/videos")
public class RestVideoController {

    private final VideoService videoService;

    public RestVideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public List<VideoMetadata> listVideos() throws IOException {
        return videoService.getVideoMetadata();
    }

    @GetMapping(value = "/{title}", produces = "video/mp4")
    public ResponseEntity<Resource> streamVideo(@PathVariable String title, @RequestHeader(required = false) String range) throws IOException {
        return videoService.streamVideo(title, range);
    }
}
