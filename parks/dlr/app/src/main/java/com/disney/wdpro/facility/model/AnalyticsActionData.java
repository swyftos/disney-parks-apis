package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class AnalyticsActionData implements Serializable {

    @JsonProperty("link.category")
    private String linkCategory;

    @JsonProperty("link.type")
    private String linkType;

    public String getLinkCategory() {
        return this.linkCategory;
    }

    public String getLinkType() {
        return this.linkType;
    }
}
