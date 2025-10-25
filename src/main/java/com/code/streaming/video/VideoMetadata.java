package com.code.streaming.video;

public class VideoMetadata {

    private String title;
    private long contentLength;

    public VideoMetadata(String title, long contentLength) {
        this.title = title;
        this.contentLength = contentLength;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getContentLength() {
        return contentLength;
    }

    public void setContentLength(long contentLength) {
        this.contentLength = contentLength;
    }
}
