package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public enum Facility$FacilityDataType {
    DESTINATION("destination"),
    RESORT_AREA("resort-area"),
    THEME_PARK("theme-park"),
    WATER_PARK("water-park"),
    ENTERTAINMENT_VENUE("Entertainment-Venue"),
    LAND("land"),
    ATTRACTIONS("Attraction"),
    DINING("restaurant"),
    DINING_EVENT("Dining-Event"),
    ENTERTAINMENT("Entertainment"),
    EVENTS("Event"),
    TOURS("tour"),
    SHOPPING("MerchandiseFacility"),
    HOTELS("resort"),
    SPAS("Spa"),
    RECREATION("Recreation"),
    RECREATION_ACTIVITY("recreation-activity"),
    GUEST_SERVICES("guest-service"),
    POINT_OF_INTEREST("point-of-interest"),
    BUS_STOP("bus-stop"),
    TRANSPORTATION("transportation"),
    PHOTOPASS("photopass"),
    AUDIO_TOUR("audio-tour"),
    UNKNOWN("Unknown");

    private String type;

    Facility$FacilityDataType(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public static Facility$FacilityDataType findByType(String str) {
        for (Facility$FacilityDataType facility$FacilityDataType : values()) {
            if (facility$FacilityDataType.getType().equalsIgnoreCase(str)) {
                return facility$FacilityDataType;
            }
        }
        return UNKNOWN;
    }
}
