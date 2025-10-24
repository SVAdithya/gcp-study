package com.code.streaming.video;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

@Controller
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping("/")
    public String listVideos(Model model) throws IOException {
        model.addAttribute("videos", videoService.listVideos());
        return "index";
    }

    @GetMapping(value = "/videos/{title}", produces = "video/mp4")
    @ResponseBody
    public ResponseEntity<Resource> streamVideo(@PathVariable String title, @RequestHeader(required = false) String range) throws IOException {
        return videoService.streamVideo(title, range);
    }
}
