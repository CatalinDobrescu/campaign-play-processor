package com.dooh.cpp.controller;

import com.dooh.cpp.data.PlayEvent;
import com.dooh.cpp.service.EventService;
import java.sql.Timestamp;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

  EventService eventService;

  public EventController(EventService eventService) {
    this.eventService = eventService;
  }

  @PostMapping("/events")
  public ResponseEntity<String> postEvents(@RequestBody PlayEventRequestBody requestBody) {

    if (requestBody.screen_id == null || requestBody.screen_id.isEmpty()) {
      return ResponseEntity.badRequest().body("screen_id is missing");
    }
    if (requestBody.campaign_id == null || requestBody.campaign_id.isEmpty()) {
      return ResponseEntity.badRequest().body("campaign_id is missing");
    }
    if (requestBody.timestamp == null) {
      return ResponseEntity.badRequest().body("timestamp is missing");
    }
    PlayEvent playEvent =
        new PlayEvent(requestBody.screen_id, requestBody.campaign_id, requestBody.timestamp);

    eventService.addEventInQueue(playEvent);

    return ResponseEntity.ok("Event was relayed: %s ".formatted(requestBody));
  }

  @GetMapping("/campaigns")
  public Map<String, Integer> displayCampaigns() {
    return eventService.getCampaignStatsList();
  }

  @PostMapping("/toggle-processing")
  public ResponseEntity<String> toggleProcessing() {
    eventService.setProcessingEnabled(!eventService.isProcessingEnabled());
    return ResponseEntity.ok("Backend Processing status: " + eventService.isProcessingEnabled());
  }
    // { "screen_id": "screen-102", "campaign_id": "cmp-2025-123", "timestamp":"2025-10-16T09:21:13Z"}
    public record PlayEventRequestBody(String screen_id, String campaign_id, Timestamp timestamp) {}
}
