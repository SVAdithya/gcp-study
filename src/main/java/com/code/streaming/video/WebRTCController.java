package com.code.streaming.video;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webrtc")
public class WebRTCController {

    @PostMapping("/signal")
    public String signal(@RequestBody String signal) {
        // In a real application, this signal would be processed and forwarded to the appropriate peer.
        // For this example, we'll just log the signal and return a success message.
        System.out.println("Received WebRTC signal: " + signal);
        return "Signal received";
    }
}
