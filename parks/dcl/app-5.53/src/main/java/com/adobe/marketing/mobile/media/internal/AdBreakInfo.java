package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AdBreakInfo {
    private static final String LOG_TAG = "AdBreakInfo";
    private final String name;
    private final long position;
    private final double startTime;

    private AdBreakInfo(String str, long j, double d) {
        this.name = str;
        this.position = j;
        this.startTime = d;
    }

    public String getName() {
        return this.name;
    }

    public long getPosition() {
        return this.position;
    }

    public double getStartTime() {
        return this.startTime;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdBreakInfo)) {
            return false;
        }
        AdBreakInfo adBreakInfo = (AdBreakInfo) obj;
        return this.name.equals(adBreakInfo.name) && this.position == adBreakInfo.position && this.startTime == adBreakInfo.startTime;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("adbreak.name", this.name);
        map.put("adbreak.position", Long.valueOf(this.position));
        map.put("adbreak.starttime", Double.valueOf(this.startTime));
        return map;
    }

    public String toString() {
        return "{ class: \"AdBreakInfo\", name: \"" + this.name + "\" position: " + this.position + " startTime: " + this.startTime + "}";
    }

    public static AdBreakInfo create(String str, long j, double d) {
        if (str == null || str.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdBreakInfo, name must not be empty", new Object[0]);
            return null;
        }
        if (j < 1) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdBreakInfo, position must be greater than zero", new Object[0]);
            return null;
        }
        if (d < 0.0d) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdBreakInfo, start time must not be less than zero", new Object[0]);
            return null;
        }
        return new AdBreakInfo(str, j, d);
    }

    public static AdBreakInfo fromObjectMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return create(DataReader.optString(map, "adbreak.name", (String) null), DataReader.optLong(map, "adbreak.position", -1L), DataReader.optDouble(map, "adbreak.starttime", -1.0d));
    }
}
