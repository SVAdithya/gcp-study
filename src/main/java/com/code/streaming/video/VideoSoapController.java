package com.code.streaming.video;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import com.code.streaming.video.GetVideoRequest;
import com.code.streaming.video.GetVideoResponse;
import com.code.streaming.video.Video;

@Endpoint
public class VideoSoapController {

    private static final String NAMESPACE_URI = "http://www.code.com/streaming/video";

    private final VideoService videoService;

    public VideoSoapController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetVideoRequest")
    @ResponsePayload
    public GetVideoResponse getVideo(@RequestPayload GetVideoRequest request) {
        GetVideoResponse response = new GetVideoResponse();
        Video video = videoService.getVideo(request.getTitle());
        response.setVideo(video);
        return response;
    }
}
