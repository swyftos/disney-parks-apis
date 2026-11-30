package com.disney.wdpro.facility.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class NextBusDestination {
    private List<NextBusArrival> arrivals;
    private int frequency;
    private String id;
    private List<NextBusService> services;
    private String status;
    private List<NextBusTransfer> transfers;

    @JsonCreator
    public NextBusDestination(@JsonProperty(NotificationCenterActivity.NOTIFICATION_ID) String str, @JsonProperty(UXProxyConstants.SemanticAction.STATUS_KEY) String str2, @JsonProperty("arrivals") List<NextBusArrival> list, @JsonProperty("transfers") List<NextBusTransfer> list2, @JsonProperty("services") List<NextBusService> list3, @JsonProperty("frequency") int i) {
        this.id = str;
        this.status = str2;
        this.arrivals = list;
        this.transfers = list2;
        this.services = list3;
        this.frequency = i;
    }

    public List<NextBusArrival> getArrivals() {
        return this.arrivals;
    }

    public int getFrequency() {
        return this.frequency;
    }

    public String getId() {
        return this.id;
    }

    public List<NextBusService> getServices() {
        return this.services;
    }

    public String getStatus() {
        return this.status;
    }

    public List<NextBusTransfer> getTransfers() {
        return this.transfers;
    }
}
