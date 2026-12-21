package com.adobe.marketing.mobile.media.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaHit {
    private final Map<String, String> customMetadata;
    private final String eventType;
    private final Map<String, Object> params;
    private final double playhead;
    private final Map<String, Object> qoeData;
    private final long ts;

    MediaHit(String str, Map<String, Object> map, Map<String, String> map2, Map<String, Object> map3, double d, long j) {
        this.eventType = str;
        this.playhead = d;
        this.ts = j;
        if (map != null) {
            this.params = new HashMap(map);
        } else {
            this.params = new HashMap();
        }
        if (map2 != null) {
            this.customMetadata = new HashMap(map2);
        } else {
            this.customMetadata = new HashMap();
        }
        if (map3 != null) {
            this.qoeData = new HashMap(map3);
        } else {
            this.qoeData = new HashMap();
        }
    }

    String getEventType() {
        return this.eventType;
    }

    Map<String, Object> getParams() {
        return this.params;
    }

    Map<String, String> getCustomMetadata() {
        return this.customMetadata;
    }

    Map<String, Object> getQoEData() {
        return this.qoeData;
    }

    double getPlayhead() {
        return this.playhead;
    }

    long getTimeStamp() {
        return this.ts;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaHit)) {
            return false;
        }
        MediaHit mediaHit = (MediaHit) obj;
        return this.eventType.equals(mediaHit.eventType) && this.params.equals(mediaHit.params) && this.customMetadata.equals(mediaHit.customMetadata) && this.qoeData.equals(mediaHit.qoeData) && this.playhead == mediaHit.playhead && this.ts == mediaHit.ts;
    }
}
