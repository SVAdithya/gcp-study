package com.code.streaming.video;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class VideoGrpcService extends VideoServiceGrpc.VideoServiceImplBase {

    private final VideoService videoService;

    public VideoGrpcService(VideoService videoService) {
        this.videoService = videoService;
    }

    @Override
    public void getVideo(VideoRequest request, StreamObserver<VideoResponse> responseObserver) {
        Video video = videoService.getVideo(request.getTitle());
        VideoResponse response = VideoResponse.newBuilder()
                .setTitle(video.getTitle())
                .setContentLength(video.getContentLength())
                .setStreamingUrl(video.getStreamingUrl())
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
