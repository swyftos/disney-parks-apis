package com.disney.wdpro.facility.model;

import com.disney.wdpro.commons.permissions.PermissionsAnalyticsKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AnalyticsActionData implements Serializable {

    @JsonProperty(PermissionsAnalyticsKt.LINK_CATEGORY)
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
