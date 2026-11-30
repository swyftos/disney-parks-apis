package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class BusStopInformation {
    private List<NextBusDestination> destinations;
    private String id;

    @JsonCreator
    public BusStopInformation(@JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String str, @JsonProperty("destinations") List<NextBusDestination> list) {
        this.id = str;
        this.destinations = list;
    }

    public List<NextBusDestination> getDestinations() {
        return this.destinations;
    }

    public String getId() {
        return this.id;
    }
}
