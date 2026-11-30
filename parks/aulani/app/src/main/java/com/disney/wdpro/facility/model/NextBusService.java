package com.disney.wdpro.facility.model;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class NextBusService {
    private static final String SERVICE_AVAILABLE = "Available";
    private String status;
    private String type;

    @JsonCreator
    public NextBusService(@JsonProperty("type") String str, @JsonProperty(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS) String str2) {
        this.type = str;
        this.status = str2;
    }

    public String getType() {
        return this.type;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isAvailable() {
        return SERVICE_AVAILABLE.equals(this.status);
    }
}
