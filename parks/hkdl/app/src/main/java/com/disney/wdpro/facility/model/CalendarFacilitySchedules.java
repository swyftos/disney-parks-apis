package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public class CalendarFacilitySchedules implements Serializable {
    private final List<Schedule> closed;
    private final Map<String, List<Schedule>> facilitySchedules;
    private final String id;
    private final Map<String, List<Schedule>> mealPeriods;
    private final List<Schedule> parkHours;
    private final List<Schedule> privateEvents;
    private final List<Schedule> refurbishments;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private List<Schedule> closed;
        private Map<String, List<Schedule>> facilitySchedules;
        private String id;
        private Map<String, List<Schedule>> mealPeriods;
        private List<Schedule> parkHours;
        private List<Schedule> privateEvents;
        private List<Schedule> refurbishments;

        public Builder() {
        }

        public CalendarFacilitySchedules build() {
            return new CalendarFacilitySchedules(this);
        }

        @JsonProperty("closed")
        public Builder closed(List<Schedule> list) {
            this.closed = list;
            return this;
        }

        @JsonProperty("facilitySchedules")
        public Builder facilitySchedules(Map<String, List<Schedule>> map) {
            this.facilitySchedules = map;
            return this;
        }

        @JsonProperty(NotificationCenterActivity.NOTIFICATION_ID)
        public Builder id(String str) {
            this.id = str;
            return this;
        }

        @JsonProperty("mealPeriods")
        public Builder mealPeriods(Map<String, List<Schedule>> map) {
            this.mealPeriods = map;
            return this;
        }

        @JsonProperty("parkHours")
        public Builder parkHours(List<Schedule> list) {
            this.parkHours = list;
            return this;
        }

        @JsonProperty("privateEvents")
        public Builder privateEvents(List<Schedule> list) {
            this.privateEvents = list;
            return this;
        }

        @JsonProperty("refurbishments")
        public Builder refurbishments(List<Schedule> list) {
            this.refurbishments = list;
            return this;
        }

        public Builder(CalendarFacilitySchedules calendarFacilitySchedules) {
            this.id = calendarFacilitySchedules.id;
            this.closed = calendarFacilitySchedules.closed;
            this.facilitySchedules = calendarFacilitySchedules.facilitySchedules;
            this.mealPeriods = calendarFacilitySchedules.mealPeriods;
            this.parkHours = calendarFacilitySchedules.parkHours;
            this.privateEvents = calendarFacilitySchedules.privateEvents;
            this.refurbishments = calendarFacilitySchedules.refurbishments;
        }
    }

    public List<Schedule> getClosed() {
        return this.closed;
    }

    public Map<String, List<Schedule>> getFacilitySchedules() {
        return this.facilitySchedules;
    }

    public String getId() {
        return this.id;
    }

    public Map<String, List<Schedule>> getMealPeriods() {
        return this.mealPeriods;
    }

    public List<Schedule> getParkHours() {
        return this.parkHours;
    }

    public List<Schedule> getPrivateEvents() {
        return this.privateEvents;
    }

    public List<Schedule> getRefurbishments() {
        return this.refurbishments;
    }

    private CalendarFacilitySchedules(Builder builder) {
        this.id = builder.id;
        this.closed = builder.closed;
        this.facilitySchedules = builder.facilitySchedules;
        this.mealPeriods = builder.mealPeriods;
        this.parkHours = builder.parkHours;
        this.privateEvents = builder.privateEvents;
        this.refurbishments = builder.refurbishments;
    }
}
