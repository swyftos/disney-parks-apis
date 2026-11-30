package com.disney.wdpro.facility.model;

import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityLocation implements Serializable {
    private static final long serialVersionUID = 1523679711709431501L;
    private LatitudeLongitudeBounds bounds;
    private String facilityId;

    private FacilityLocation(Builder builder) {
        this.facilityId = builder.facilityId;
        if (builder.southWestLatitudeLongitude != null && builder.northEastLatitudeLongitude != null) {
            this.bounds = new LatitudeLongitudeBounds(builder.southWestLatitudeLongitude, builder.northEastLatitudeLongitude);
            return;
        }
        throw new IllegalStateException("Missing one or both Latitude Longitude Bounds");
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public LatitudeLongitudeBounds getLocationBounds() {
        return this.bounds;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private String facilityId;
        private LatitudeLongitude northEastLatitudeLongitude;
        private LatitudeLongitude southWestLatitudeLongitude;

        public Builder() {
        }

        public Builder(FacilityLocation facilityLocation) {
            this.facilityId = facilityLocation.facilityId;
            this.northEastLatitudeLongitude = facilityLocation.getLocationBounds().getNortheast();
            this.southWestLatitudeLongitude = facilityLocation.getLocationBounds().getSouthwest();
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

        @JsonProperty("southwest")
        public Builder southWest(LatitudeLongitudeWrapper latitudeLongitudeWrapper) {
            this.southWestLatitudeLongitude = latitudeLongitudeWrapper;
            return this;
        }

        @JsonProperty("northeast")
        public Builder northEast(LatitudeLongitudeWrapper latitudeLongitudeWrapper) {
            this.northEastLatitudeLongitude = latitudeLongitudeWrapper;
            return this;
        }

        public FacilityLocation build() {
            return new FacilityLocation(this);
        }
    }

    private static final class LatitudeLongitudeWrapper extends LatitudeLongitude {
        private LatitudeLongitudeWrapper() {
            super(0.0d, 0.0d);
        }
    }
}
