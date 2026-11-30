package com.disney.wdpro.facilityui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Inventory implements Serializable {
    private String endDateTime;
    private String facilityId;
    private String facilityType;
    private boolean isAvailable;
    private String startDateTime;

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityType() {
        return this.facilityType;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public String toString() {
        return this.facilityId + this.facilityType + this.startDateTime + this.endDateTime + this.isAvailable;
    }
}
