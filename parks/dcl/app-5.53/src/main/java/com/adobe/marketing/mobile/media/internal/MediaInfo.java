package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MediaConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaInfo {
    private static final long DEFAULTPREROLLWAITTIME = 250;
    private static final boolean DEFAULT_GRANULAR_AD_TRACKING_ENABLED = false;
    private static final String LOG_TAG = "MediaInfo";
    private static final String MEDIATYPEAUDIO = "audio";
    private static final String MEDIATYPEVIDEO = "video";
    private final String id;
    private final boolean isGranularAdTrackingEnabled;
    private final double length;
    private final MediaType mediaType;
    private final String name;
    private final long prerollWaitTime;
    private final boolean resumed;
    private final String streamType;

    private MediaInfo(String str, String str2, String str3, MediaType mediaType, double d, boolean z, long j, boolean z2) {
        this.id = str;
        this.name = str2;
        this.streamType = str3;
        this.mediaType = mediaType;
        this.length = d;
        this.resumed = z;
        this.prerollWaitTime = j;
        this.isGranularAdTrackingEnabled = z2;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getStreamType() {
        return this.streamType;
    }

    public MediaType getMediaType() {
        return this.mediaType;
    }

    public String getMediaTypeString() {
        return this.mediaType == MediaType.Video ? MEDIATYPEVIDEO : MEDIATYPEAUDIO;
    }

    public double getLength() {
        return this.length;
    }

    public boolean isResumed() {
        return this.resumed;
    }

    public long getPrerollWaitTime() {
        return this.prerollWaitTime;
    }

    boolean isGranularAdTrackingEnabled() {
        return this.isGranularAdTrackingEnabled;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaInfo)) {
            return false;
        }
        MediaInfo mediaInfo = (MediaInfo) obj;
        return this.id.equals(mediaInfo.id) && this.name.equals(mediaInfo.name) && this.streamType.equals(mediaInfo.streamType) && this.mediaType.equals(mediaInfo.mediaType) && this.length == mediaInfo.length && this.resumed == mediaInfo.resumed && this.isGranularAdTrackingEnabled == mediaInfo.isGranularAdTrackingEnabled;
    }

    private String getMediaTypeAsString() {
        return this.mediaType == MediaType.Video ? MEDIATYPEVIDEO : MEDIATYPEAUDIO;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("media.id", this.id);
        map.put("media.name", this.name);
        map.put("media.streamtype", this.streamType);
        map.put("media.type", getMediaTypeAsString());
        map.put("media.length", Double.valueOf(this.length));
        map.put(MediaConstants.MediaObjectKey.RESUMED, Boolean.valueOf(this.resumed));
        map.put(MediaConstants.MediaObjectKey.PREROLL_TRACKING_WAITING_TIME, Long.valueOf(this.prerollWaitTime));
        return map;
    }

    public String toString() {
        return "{ class: \"MediaInfo\", id: \"" + this.id + "\" name: \"" + this.name + "\" length: " + this.length + " streamType: \"" + this.streamType + "\" mediaType: \"" + getMediaTypeAsString() + "\" resumed: " + this.resumed + " prerollWaitTime: " + this.prerollWaitTime + "}";
    }

    public static MediaInfo fromObjectMap(Map<String, Object> map) {
        MediaType mediaType;
        if (map == null) {
            return null;
        }
        String strOptString = DataReader.optString(map, "media.name", (String) null);
        String strOptString2 = DataReader.optString(map, "media.id", (String) null);
        String strOptString3 = DataReader.optString(map, "media.streamtype", (String) null);
        String strOptString4 = DataReader.optString(map, "media.type", (String) null);
        if (strOptString4 == null) {
            Log.debug("Media", LOG_TAG, "fromObjectMap - Error parsing MediaInfo, invalid media type", new Object[0]);
            return null;
        }
        if (strOptString4.equalsIgnoreCase(MEDIATYPEAUDIO)) {
            mediaType = MediaType.Audio;
        } else {
            if (!strOptString4.equalsIgnoreCase(MEDIATYPEVIDEO)) {
                Log.debug("Media", LOG_TAG, "fromObjectMap - Error parsing MediaInfo, invalid media type", new Object[0]);
                return null;
            }
            mediaType = MediaType.Video;
        }
        return create(strOptString2, strOptString, strOptString3, mediaType, DataReader.optDouble(map, "media.length", -1.0d), DataReader.optBoolean(map, MediaConstants.MediaObjectKey.RESUMED, false), DataReader.optLong(map, MediaConstants.MediaObjectKey.PREROLL_TRACKING_WAITING_TIME, DEFAULTPREROLLWAITTIME), DataReader.optBoolean(map, MediaConstants.MediaObjectKey.GRANULAR_AD_TRACKING, false));
    }

    public static MediaInfo create(String str, String str2, String str3, MediaType mediaType, double d) {
        return create(str, str2, str3, mediaType, d, false, DEFAULTPREROLLWAITTIME, false);
    }

    public static MediaInfo create(String str, String str2, String str3, MediaType mediaType, double d, boolean z) {
        return create(str, str2, str3, mediaType, d, z, DEFAULTPREROLLWAITTIME, false);
    }

    public static MediaInfo create(String str, String str2, String str3, MediaType mediaType, double d, boolean z, long j, boolean z2) {
        if (str == null || str.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating MediaInfo, id must not be empty", new Object[0]);
            return null;
        }
        if (str2 == null || str2.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating MediaInfo, name must not be empty", new Object[0]);
            return null;
        }
        if (str3 == null || str3.length() == 0) {
            Log.debug("Media", LOG_TAG, "create - Error creating MediaInfo, stream type must not be empty", new Object[0]);
            return null;
        }
        if (d < 0.0d) {
            Log.debug("Media", LOG_TAG, "create - Error creating MediaInfo, length must not be less than zero", new Object[0]);
            return null;
        }
        return new MediaInfo(str, str2, str3, mediaType, d, z, j, z2);
    }
}
