package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonDeserialize(builder = Builder.class)
public final class Appearance implements Serializable {
    private static final long serialVersionUID = 5082826033060668509L;
    private String ancestorLandId;
    private String ancestorLandName;
    private String characterId;
    private String endTime;
    private String facilityId;
    private double latitude;
    private String locationId;
    private String locationName;
    private double longitude;
    private String startTime;

    private Appearance(Builder builder) {
        this.characterId = builder.characterId;
        this.facilityId = builder.facilityId;
        this.startTime = builder.startTime;
        this.endTime = builder.endTime;
        this.ancestorLandId = builder.ancestorLandId;
        this.ancestorLandName = builder.ancestorLandName;
        this.locationName = builder.locationName;
        this.longitude = builder.longitude;
        this.latitude = builder.latitude;
        this.locationId = builder.locationId;
    }

    public String getCharacterId() {
        return this.characterId;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getAncestorLandId() {
        return this.ancestorLandId;
    }

    public String getAncestorLandName() {
        return this.ancestorLandName;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public String getLocationId() {
        return this.locationId;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private String ancestorLandId;
        private String ancestorLandName;
        private String characterId;
        private String endTime;
        private String facilityId;
        private double latitude;
        private String locationId;
        private String locationName;
        private double longitude;
        private String startTime;

        public Builder() {
        }

        public Builder(Appearance appearance) {
            this.characterId = appearance.characterId;
            this.facilityId = appearance.facilityId;
            this.startTime = appearance.startTime;
            this.endTime = appearance.endTime;
            this.ancestorLandId = appearance.ancestorLandId;
            this.ancestorLandName = appearance.ancestorLandName;
            this.locationName = appearance.ancestorLandName;
            this.longitude = appearance.longitude;
            this.latitude = appearance.latitude;
            this.locationId = appearance.locationId;
        }

        public Builder characterId(String str) {
            this.characterId = str;
            return this;
        }

        public Builder locationId(String str) {
            this.locationId = str;
            return this;
        }

        public Builder facilityId(String str) {
            this.facilityId = str;
            return this;
        }

        public Builder startTime(String str) {
            this.startTime = str;
            return this;
        }

        public Builder endTime(String str) {
            this.endTime = str;
            return this;
        }

        public Builder ancestorLandId(String str) {
            this.ancestorLandId = str;
            return this;
        }

        public Builder ancestorLandName(String str) {
            this.ancestorLandName = str;
            return this;
        }

        public Builder locationName(String str) {
            this.locationName = str;
            return this;
        }

        public Builder longitude(double d) {
            this.longitude = d;
            return this;
        }

        public Builder latitude(double d) {
            this.latitude = d;
            return this;
        }

        public Appearance build() {
            return new Appearance(this);
        }
    }
}
