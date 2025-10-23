package com.dooh.cpp.data;

public interface PlayEventMapper {

  static PlayEventDocument toPlayEventDocument(PlayEvent playEvent) {

    return new PlayEventDocument(
        playEvent.getScreenId(), playEvent.getCampaignID(), playEvent.getTimestamp());
  }

  static PlayEvent toPlayEvent(PlayEventDocument playEventDocument) {
    return new PlayEvent(
        playEventDocument.getScreenId(),
        playEventDocument.getCampaignID(),
        playEventDocument.getTimestamp());
  }
}
