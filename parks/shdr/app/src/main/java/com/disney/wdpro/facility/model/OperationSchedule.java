package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OperationSchedule implements Serializable {
    private String endTime;
    private String facilityId;
    private String facilityType;
    private boolean isOperating;
    private String mappingId = "";
    private String startTime;

    public String getEndTime() {
        return this.endTime;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityType() {
        return this.facilityType;
    }

    public boolean getIsOperating() {
        return this.isOperating;
    }

    public String getMappingId() {
        return this.mappingId;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setFacilityType(String str) {
        this.facilityType = str;
    }

    public void setOperating(boolean z) {
        this.isOperating = z;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }
}
