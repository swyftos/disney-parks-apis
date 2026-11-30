package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NearbyFacility implements Serializable {
    private FacilityDisplayInType displayInType;
    private Double distance;
    private String facilityId;

    public FacilityDisplayInType getDisplayInType() {
        return this.displayInType;
    }

    public Double getDistance() {
        return this.distance;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public void setDisplayInType(FacilityDisplayInType facilityDisplayInType) {
        this.displayInType = facilityDisplayInType;
    }

    public void setDistance(Double d) {
        this.distance = d;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public String toString() {
        return this.facilityId + this.distance + this.displayInType;
    }
}
