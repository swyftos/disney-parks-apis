package com.disney.wdpro.facility.dto;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FacetDTO {
    private String facetId;
    private String group;
    private String name;
    private String subGroup;

    @SerializedName(NotificationCenterActivity.NOTIFICATION_ID)
    private String urlFriendlyId;

    public String getFacetId() {
        return this.facetId;
    }

    public String getGroup() {
        return this.group;
    }

    public String getName() {
        return this.name;
    }

    public String getSubGroup() {
        return this.subGroup;
    }

    public String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }
}
