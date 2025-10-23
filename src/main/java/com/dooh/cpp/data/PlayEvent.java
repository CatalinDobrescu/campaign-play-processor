package com.dooh.cpp.data;

import java.sql.Timestamp;
import lombok.Data;

@Data
public class PlayEvent {

  String screenId;
  String campaignID;
  Timestamp timestamp;

  public PlayEvent(String screenId, String campaignID, Timestamp timestamp) {
    this.screenId = screenId;
    this.campaignID = campaignID;
    this.timestamp = timestamp;
  }
}
