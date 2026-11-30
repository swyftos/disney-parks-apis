package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsActionData implements Serializable {

    @JsonProperty(OlciAnalyticsUtils.LINK_CATEGORY_KEY)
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
