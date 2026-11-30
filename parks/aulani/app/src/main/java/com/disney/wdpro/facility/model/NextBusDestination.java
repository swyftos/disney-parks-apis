package com.disney.wdpro.facility.model;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
    public NextBusDestination(@JsonProperty("id") String str, @JsonProperty(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS) String str2, @JsonProperty("arrivals") List<NextBusArrival> list, @JsonProperty("transfers") List<NextBusTransfer> list2, @JsonProperty("services") List<NextBusService> list3, @JsonProperty("frequency") int i) {
        this.id = str;
        this.status = str2;
        this.arrivals = list;
        this.transfers = list2;
        this.services = list3;
        this.frequency = i;
    }

    public String getId() {
        return this.id;
    }

    public String getStatus() {
        return this.status;
    }

    public List<NextBusArrival> getArrivals() {
        return this.arrivals;
    }

    public List<NextBusTransfer> getTransfers() {
        return this.transfers;
    }

    public List<NextBusService> getServices() {
        return this.services;
    }

    public int getFrequency() {
        return this.frequency;
    }
}
