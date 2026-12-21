package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.Media;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MediaObject {
    private static final String LOG_TAG = "MediaObject";

    public static HashMap<String, Object> createMediaInfo(String str, String str2, String str3, Media.MediaType mediaType, double d) {
        MediaInfo mediaInfoCreate = MediaInfo.create(str, str2, str3, mediaType == Media.MediaType.Video ? MediaType.Video : MediaType.Audio, d);
        if (mediaInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createTracker - Error creating media object", new Object[0]);
            return new HashMap<>();
        }
        return mediaInfoCreate.toObjectMap();
    }

    public static HashMap<String, Object> createAdBreakInfo(String str, long j, double d) {
        AdBreakInfo adBreakInfoCreate = AdBreakInfo.create(str, j, d);
        if (adBreakInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createAdBreakInfo - Error creating adBreak object", new Object[0]);
            return new HashMap<>();
        }
        return adBreakInfoCreate.toObjectMap();
    }

    public static HashMap<String, Object> createAdInfo(String str, String str2, long j, double d) {
        AdInfo adInfoCreate = AdInfo.create(str2, str, j, d);
        if (adInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createAdInfo - Error creating ad object", new Object[0]);
            return new HashMap<>();
        }
        return adInfoCreate.toObjectMap();
    }

    public static HashMap<String, Object> createChapterInfo(String str, long j, double d, double d2) {
        ChapterInfo chapterInfoCreate = ChapterInfo.create(str, j, d, d2);
        if (chapterInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createChapterInfo - Error creating chapter object", new Object[0]);
            return new HashMap<>();
        }
        return chapterInfoCreate.toObjectMap();
    }

    public static HashMap<String, Object> createQoEInfo(double d, double d2, double d3, double d4) {
        QoEInfo qoEInfoCreate = QoEInfo.create(d, d2, d3, d4);
        if (qoEInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createQoEInfo - Error creating qoe object", new Object[0]);
            return new HashMap<>();
        }
        return qoEInfoCreate.toObjectMap();
    }

    public static HashMap<String, Object> createStateInfo(String str) {
        StateInfo stateInfoCreate = StateInfo.create(str);
        if (stateInfoCreate == null) {
            Log.error("Media", LOG_TAG, "createStateInfo - Error creating state object", new Object[0]);
            return new HashMap<>();
        }
        return stateInfoCreate.toObjectMap();
    }

    public static boolean isValidMediaInfo(Map<String, Object> map) {
        return MediaInfo.fromObjectMap(map) != null;
    }
}
