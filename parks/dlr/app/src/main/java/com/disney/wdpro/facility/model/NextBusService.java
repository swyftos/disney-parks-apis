package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class NextBusService {
    private static final String SERVICE_AVAILABLE = "Available";
    private String status;
    private String type;

    @JsonCreator
    public NextBusService(@JsonProperty("type") String str, @JsonProperty("status") String str2) {
        this.type = str;
        this.status = str2;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public boolean isAvailable() {
        return SERVICE_AVAILABLE.equals(this.status);
    }
}
