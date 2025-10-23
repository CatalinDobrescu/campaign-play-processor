package com.dooh.cpp.service;

import com.dooh.cpp.data.PlayEvent;
import com.dooh.cpp.data.PlayEventDocument;
import com.dooh.cpp.utils.PlayEventRepository;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import lombok.Getter;
import lombok.Setter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import static com.dooh.cpp.data.PlayEventMapper.toPlayEventDocument;

@Service
public class EventService {

  @Getter @Setter private boolean processingEnabled;
  final Queue<PlayEvent> playEventQueue;
  @Getter Map<String, Integer> campaignStatsList;
  private PlayEventRepository repository;

  public EventService(PlayEventRepository repository) {
    this.repository = repository;
    processingEnabled = true;
    playEventQueue = new LinkedList<>();
    campaignStatsList = new HashMap<>();
  }

  public void addEventInQueue(PlayEvent playEvent) {
    playEventQueue.add(playEvent);
  }

  @Scheduled(fixedRate = 5000)
  private void AsyncCampaignUpdater() {
    if (!processingEnabled) {
      System.out.println("Processing is disabled.");
      return;
    }

    while (!playEventQueue.isEmpty()) {
      PlayEvent playEvent = playEventQueue.poll();
      saveEventToDb(playEvent);
      campaignStatsList.put(
          playEvent.getCampaignID(),
          campaignStatsList.getOrDefault(playEvent.getCampaignID(), 0) + 1);
    }
  }

  public void saveEventToDb(PlayEvent playEvent) {
    repository.save(toPlayEventDocument(playEvent));
  }
}
