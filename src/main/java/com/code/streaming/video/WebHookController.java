package com.code.streaming.video;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
public class WebHookController {

    @PostMapping("/video")
    public String handleVideoEvent(@RequestBody String event) {
        // In a real application, this event would be processed to trigger some action.
        // For this example, we'll just log the event and return a success message.
        System.out.println("Received WebHook event: " + event);
        return "Event received";
    }
}
