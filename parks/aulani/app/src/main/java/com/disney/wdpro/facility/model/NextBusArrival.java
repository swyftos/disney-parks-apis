package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class NextBusArrival {
    private String atDestination;
    private String atStop;

    @JsonCreator
    public NextBusArrival(@JsonProperty("atStop") String str, @JsonProperty("atDestination") String str2) {
        this.atStop = str;
        this.atDestination = str2;
    }

    public String getAtStop() {
        return this.atStop;
    }

    public String getAtDestination() {
        return this.atDestination;
    }
}
