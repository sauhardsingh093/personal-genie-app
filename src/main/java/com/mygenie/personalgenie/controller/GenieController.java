// src/main/java/com/mygenie/personalgenie/controller/GenieController.java
package com.mygenie.personalgenie.controller;

import com.mygenie.personalgenie.service.GenieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for the Personal Genie application.
 * Exposes endpoints to get empowering messages or limiting beliefs.
 */
@RestController // Marks this class as a REST controller, meaning all methods return data directly (not views)
@RequestMapping("/api/genie") // Base path for all endpoints in this controller (e.g., /api/genie/message)
public class GenieController {

    private final GenieService genieService; // Injected GenieService

    /**
     * Constructor for dependency injection. Spring will provide the GenieService instance.
     */
    public GenieController(GenieService genieService) {
        this.genieService = genieService;
    }

    /**
     * Endpoint to get a genie message based on the user's feeling.
     * Example usage: GET http://localhost:8080/api/genie/message?feeling=stressed
     * Example usage: GET http://localhost:8080/api/genie/message?feeling=happy
     *
     * @param feeling The user's current feeling (e.g., "sad", "happy", "stressed").
     * @return A relevant message from the genie.
     */
    @GetMapping("/message") // Maps HTTP GET requests to /api/genie/message
    public String getGenieMessage(@RequestParam String feeling) {
        return genieService.getGenieMessage(feeling);
    }

    /**
     * Endpoint to get a random limiting belief.
     * Example usage: GET http://localhost:8080/api/genie/limiting-belief
     *
     * @return A random limiting belief string.
     */
    @GetMapping("/limiting-belief") // Maps HTTP GET requests to /api/genie/limiting-belief
    public String getLimitingBelief() {
        return genieService.getLimitingBeliefMessage();
    }

    @GetMapping("/preferred-feeling")
    public String getPreferredFeeling(@RequestParam String current_feeling){
        return genieService.get_preferred_feeling(current_feeling);
    }

    @GetMapping("preferred-feelings-batch")
    public List<String> getPreferredFeelingsBatch(@RequestParam String feelings){
        return genieService.getPreferredFeelingsForBatch(feelings);
    }

    @GetMapping("/easy-buttons")
    public List<String> getEasyButtonEvents(@RequestParam String feelings){
        return genieService.findEasyButtonEventsByFeelings(feelings);
    }
}