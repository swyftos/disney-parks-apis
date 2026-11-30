package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityLocation implements Serializable {
    private static final long serialVersionUID = 1523679711709431501L;
    private com.disney.wdpro.commons.utils.q bounds;
    private String facilityId;

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private String facilityId;
        private com.disney.wdpro.commons.utils.p northEastLatitudeLongitude;
        private com.disney.wdpro.commons.utils.p southWestLatitudeLongitude;

        public Builder() {
        }

        public FacilityLocation build() {
            return new FacilityLocation(this);
        }

        public Builder facilityId(String str) {
            this.facilityId = str;
            return this;
        }

        @JsonProperty("northeast")
        public Builder northEast(LatitudeLongitudeWrapper latitudeLongitudeWrapper) {
            this.northEastLatitudeLongitude = latitudeLongitudeWrapper;
            return this;
        }

        public Builder northEastLatitudeLongitude(double d, double d2) {
            this.northEastLatitudeLongitude = new com.disney.wdpro.commons.utils.p(d, d2);
            return this;
        }

        @JsonProperty("southwest")
        public Builder southWest(LatitudeLongitudeWrapper latitudeLongitudeWrapper) {
            this.southWestLatitudeLongitude = latitudeLongitudeWrapper;
            return this;
        }

        public Builder southWestLatitudeLongitude(double d, double d2) {
            this.southWestLatitudeLongitude = new com.disney.wdpro.commons.utils.p(d, d2);
            return this;
        }

        public Builder(FacilityLocation facilityLocation) {
            this.facilityId = facilityLocation.facilityId;
            this.northEastLatitudeLongitude = facilityLocation.getLocationBounds().c();
            this.southWestLatitudeLongitude = facilityLocation.getLocationBounds().d();
        }
    }

    private static final class LatitudeLongitudeWrapper extends com.disney.wdpro.commons.utils.p {
        private LatitudeLongitudeWrapper() {
            super(0.0d, 0.0d);
        }
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public com.disney.wdpro.commons.utils.q getLocationBounds() {
        return this.bounds;
    }

    private FacilityLocation(Builder builder) {
        this.facilityId = builder.facilityId;
        if (builder.southWestLatitudeLongitude == null || builder.northEastLatitudeLongitude == null) {
            throw new IllegalStateException("Missing one or both Latitude Longitude Bounds");
        }
        this.bounds = new com.disney.wdpro.commons.utils.q(builder.southWestLatitudeLongitude, builder.northEastLatitudeLongitude);
    }
}
