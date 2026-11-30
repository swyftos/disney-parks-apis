package com.disney.wdpro.facility.model;

import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityLocation implements Serializable {
    private static final long serialVersionUID = 1523679711709431501L;
    private LatitudeLongitudeBounds bounds;
    private String facilityId;

    public static class Builder {
        private String facilityId;
        private LatitudeLongitude northEastLatitudeLongitude;
        private LatitudeLongitude southWestLatitudeLongitude;

        public FacilityLocation build() {
            return new FacilityLocation(this);
        }

        public Builder facilityId(String str) {
            this.facilityId = str;
            return this;
        }

        public Builder northEastLatitudeLongitude(double d, double d2) {
            this.northEastLatitudeLongitude = new LatitudeLongitude(d, d2);
            return this;
        }

        public Builder southWestLatitudeLongitude(double d, double d2) {
            this.southWestLatitudeLongitude = new LatitudeLongitude(d, d2);
            return this;
        }
    }

    private FacilityLocation(Builder builder) {
        this.facilityId = builder.facilityId;
        if (builder.southWestLatitudeLongitude == null || builder.northEastLatitudeLongitude == null) {
            throw new IllegalStateException("Missing one or both Latitude Longitude Bounds");
        }
        this.bounds = new LatitudeLongitudeBounds(builder.southWestLatitudeLongitude, builder.northEastLatitudeLongitude);
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public LatitudeLongitudeBounds getLocationBounds() {
        return this.bounds;
    }
}
