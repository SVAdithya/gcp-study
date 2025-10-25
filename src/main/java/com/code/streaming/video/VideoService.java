package com.code.streaming.video;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VideoService {

    private final ResourcePatternResolver resourceResolver;

    public VideoService(ResourcePatternResolver resourceResolver) {
        this.resourceResolver = resourceResolver;
    }

    public List<VideoMetadata> getVideoMetadata() throws IOException {
        Resource[] resources = resourceResolver.getResources("classpath:static/videos/*");
        return Arrays.stream(resources)
                .map(resource -> {
                    try {
                        return new VideoMetadata(resource.getFilename(), resource.contentLength());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toList());
    }

    public Video getVideo(String title) {
        try {
            Resource resource = resourceResolver.getResource("classpath:static/videos/" + title);
            long resourceLength = resource.contentLength();
            Video video = new Video();
            video.setTitle(title);
            video.setContentLength(resourceLength);
            video.setStreamingUrl("/rest/videos/" + title);
            return video;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<Resource> streamVideo(String title, String range) throws IOException {
        Resource resource = resourceResolver.getResource("classpath:static/videos/" + title);
        long resourceLength = resource.contentLength();

        if (range == null || range.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .contentType(MediaType.valueOf("video/mp4"))
                    .header("Accept-Ranges", "bytes")
                    .header("Content-Length", String.valueOf(resourceLength))
                    .body(resource);
        }

        long start = 0;
        long end = resourceLength - 1;

        String[] ranges = range.substring("bytes=".length()).split("-");
        start = Long.parseLong(ranges[0]);
        if (ranges.length > 1) {
            end = Long.parseLong(ranges[1]);
        }

        long contentLength = (end - start) + 1;

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                .contentType(MediaType.valueOf("video/mp4"))
                .header("Accept-Ranges", "bytes")
                .header("Content-Length", String.valueOf(contentLength))
                .header("Content-Range", "bytes " + start + "-" + end + "/" + resourceLength)
                .body(resource);
    }
}
