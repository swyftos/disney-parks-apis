package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ReserveEntriesModel implements Serializable {
    private boolean activeToggle;
    private String facilityId;
    private String routPath;
    private String thumbnailUrl;
    private String titleEn;
    private String titleZh;

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getRoutPath() {
        return this.routPath;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getTitleEn() {
        return this.titleEn;
    }

    public String getTitleZh() {
        return this.titleZh;
    }

    public boolean isActiveToggle() {
        return this.activeToggle;
    }

    public void setActiveToggle(boolean z) {
        this.activeToggle = z;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setRoutPath(String str) {
        this.routPath = str;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public void setTitleEn(String str) {
        this.titleEn = str;
    }

    public void setTitleZh(String str) {
        this.titleZh = str;
    }

    public String toString() {
        return "ReserveEntriesModel{facilityId='" + this.facilityId + "', thumbnailUrl='" + this.thumbnailUrl + "', titleZh='" + this.titleZh + "', titleEn='" + this.titleEn + "', routPath='" + this.routPath + "', activeToggle=" + this.activeToggle + '}';
    }
}
