package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class ChapterInfo {
    private static final String LOG_TAG = "ChapterInfo";
    private final double length;
    private final String name;
    private final long position;
    private final double startTime;

    private ChapterInfo(String str, long j, double d, double d2) {
        this.name = str;
        this.position = j;
        this.startTime = d;
        this.length = d2;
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

    public double getLength() {
        return this.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChapterInfo)) {
            return false;
        }
        ChapterInfo chapterInfo = (ChapterInfo) obj;
        return this.name.equals(chapterInfo.name) && this.position == chapterInfo.position && this.startTime == chapterInfo.startTime && this.length == chapterInfo.length;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("chapter.name", this.name);
        map.put("chapter.position", Long.valueOf(this.position));
        map.put("chapter.starttime", Double.valueOf(this.startTime));
        map.put("chapter.length", Double.valueOf(this.length));
        return map;
    }

    public String toString() {
        return "{ class: \"ChapterInfo\", name: \"" + this.name + "\" position: " + this.position + " startTime: " + this.startTime + " length: " + this.length + "}";
    }

    public static ChapterInfo create(String str, long j, double d, double d2) {
        if (str == null || str.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating ChapterInfo, name must not be empty", new Object[0]);
            return null;
        }
        if (j < 1) {
            Log.debug("Media", LOG_TAG, "create - Error creating ChapterInfo, position must be greater than zero", new Object[0]);
            return null;
        }
        if (d < 0.0d) {
            Log.debug("Media", LOG_TAG, "create - Error creating ChapterInfo, start time must not be less than zero", new Object[0]);
            return null;
        }
        if (d2 < 0.0d) {
            Log.debug("Media", LOG_TAG, "create - Error creating ChapterInfo, length must not be less than zero", new Object[0]);
            return null;
        }
        return new ChapterInfo(str, j, d, d2);
    }

    public static ChapterInfo fromObjectMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return create(DataReader.optString(map, "chapter.name", (String) null), DataReader.optLong(map, "chapter.position", -1L), DataReader.optDouble(map, "chapter.starttime", -1.0d), DataReader.optDouble(map, "chapter.length", -1.0d));
    }
}
