package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Experience implements Serializable {
    private static final long serialVersionUID = 1;
    private ExperienceStatus experienceStatus;
    private final String facilityDbId;
    private final String facilityId;
    private final String facilityType;
    private final String locationDbId;
    private final String locationId;
    private final String locationType;
    private final String parkId;
    private final boolean viewArea;

    public Experience(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.parkId = str;
        this.facilityId = str2;
        this.facilityType = str3;
        this.locationId = str4;
        this.locationType = str5;
        this.facilityDbId = str6;
        this.locationDbId = str7;
        this.viewArea = (str2 == null || str2.equals(str4)) ? false : true;
    }

    public ExperienceStatus getExperienceStatus() {
        return this.experienceStatus;
    }

    public String getFacilityDbId() {
        return this.facilityDbId.contains("entityType=Restaurant") ? this.facilityDbId.replace("entityType=Restaurant", "entityType=restaurant") : this.facilityDbId;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityType() {
        return "Restaurant".equals(this.facilityType) ? "restaurant" : this.facilityType;
    }

    public String getLocationDbId() {
        return this.locationDbId;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getLocationType() {
        return this.locationType;
    }

    public String getParkId() {
        return this.parkId;
    }

    public boolean hasViewArea() {
        return this.viewArea;
    }

    public void setExperienceStatus(ExperienceStatus experienceStatus) {
        this.experienceStatus = experienceStatus;
    }
}
