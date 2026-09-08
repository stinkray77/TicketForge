package com.ray.ticketforge.event;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    @GetMapping("/events/{id}")
    public EventResponse getEvent(@PathVariable long id) {
        return new EventResponse(
                id,
                "ColdPlay - Music of the Spheres",
                "National Stadium");
    }
}
