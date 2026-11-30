package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class NextBusTransfer {
    private String id;

    @JsonCreator
    public NextBusTransfer(@JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String str) {
        this.id = str;
    }

    public String getId() {
        return this.id;
    }
}
