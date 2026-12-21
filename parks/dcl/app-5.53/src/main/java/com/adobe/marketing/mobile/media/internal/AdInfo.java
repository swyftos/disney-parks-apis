package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AdInfo {
    private static final String LOG_TAG = "AdInfo";
    private final String id;
    private final double length;
    private final String name;
    private final long position;

    private AdInfo(String str, String str2, long j, double d) {
        this.id = str;
        this.name = str2;
        this.position = j;
        this.length = d;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public long getPosition() {
        return this.position;
    }

    public double getLength() {
        return this.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdInfo)) {
            return false;
        }
        AdInfo adInfo = (AdInfo) obj;
        return this.id.equals(adInfo.id) && this.name.equals(adInfo.name) && this.position == adInfo.position && this.length == adInfo.length;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("ad.id", this.id);
        map.put("ad.name", this.name);
        map.put("ad.position", Long.valueOf(this.position));
        map.put("ad.length", Double.valueOf(this.length));
        return map;
    }

    public String toString() {
        return "{ class: \"AdInfo\", id: \"" + this.id + "\" name: \"" + this.name + "\" position: " + this.position + " length: " + this.length + "}";
    }

    public static AdInfo create(String str, String str2, long j, double d) {
        if (str == null || str.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdInfo, id must not be empty", new Object[0]);
            return null;
        }
        if (str2 == null || str2.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdInfo, name must not be empty", new Object[0]);
            return null;
        }
        if (j < 1) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdInfo, position must be greater than zero", new Object[0]);
            return null;
        }
        if (d < 0.0d) {
            Log.debug("Media", LOG_TAG, "create - Error creating AdInfo, length cannot be less than zero", new Object[0]);
            return null;
        }
        return new AdInfo(str, str2, j, d);
    }

    public static AdInfo fromObjectMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return create(DataReader.optString(map, "ad.id", (String) null), DataReader.optString(map, "ad.name", (String) null), DataReader.optLong(map, "ad.position", -1L), DataReader.optDouble(map, "ad.length", -1.0d));
    }
}
