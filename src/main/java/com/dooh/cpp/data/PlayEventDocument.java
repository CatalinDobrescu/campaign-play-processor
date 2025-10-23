package com.dooh.cpp.data;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.sql.Timestamp;

@Data
@Document
public class PlayEventDocument {

    @Id
    private String id;
    String screenId;
    String campaignID;
    Timestamp timestamp;

    public PlayEventDocument(String screenId, String campaignID, Timestamp timestamp) {
        this.screenId = screenId;
        this.campaignID = campaignID;
        this.timestamp = timestamp;
    }

}