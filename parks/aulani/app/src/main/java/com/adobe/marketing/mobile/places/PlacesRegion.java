package com.adobe.marketing.mobile.places;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class PlacesRegion extends PlacesPOI {
    static final String PLACE_EVENT_ENTRY = "entry";
    static final String PLACE_EVENT_EXIT = "exit";
    static final String PLACE_EVENT_NONE = "none";
    private final String placeEventType;
    private final PlacesPOI poi;
    private final long timestamp;

    long getTimestamp() {
        return this.timestamp;
    }

    Map<String, Object> getRegionEventData() {
        HashMap map = new HashMap();
        map.put("triggeringregion", this.poi.toMap());
        map.put("regioneventtype", getPlaceEventType());
        map.put("timestamp", Long.valueOf(getTimestamp()));
        return map;
    }

    PlacesRegion(PlacesPOI placesPOI, String str, long j) {
        super(placesPOI);
        this.poi = placesPOI;
        this.placeEventType = str;
        this.timestamp = j;
    }

    PlacesPOI getPoi() {
        return this.poi;
    }

    String getPlaceEventType() {
        return this.placeEventType;
    }

    String getExperienceEventType() {
        String str = this.placeEventType;
        str.hashCode();
        if (str.equals(PLACE_EVENT_EXIT)) {
            return "location.exit";
        }
        if (str.equals(PLACE_EVENT_ENTRY)) {
            return "location.entry";
        }
        return "";
    }
}
