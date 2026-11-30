package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class BusStopInformation {
    private List<NextBusDestination> destinations;
    private String id;

    @JsonCreator
    public BusStopInformation(@JsonProperty("id") String str, @JsonProperty("destinations") List<NextBusDestination> list) {
        this.id = str;
        this.destinations = list;
    }

    public String getId() {
        return this.id;
    }

    public List<NextBusDestination> getDestinations() {
        return this.destinations;
    }
}
