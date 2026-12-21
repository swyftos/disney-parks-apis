package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class KonductorConfig {
    private static final String JSON_KEY_GATEWAY = "konductorConfig";
    private static final String JSON_KEY_STREAMING = "streaming";
    private static final String JSON_KEY_STREAMING_ENABLED = "enabled";
    private static final String JSON_KEY_STREAMING_LINE_FEED = "lineFeed";
    private static final String JSON_KEY_STREAMING_RECORD_SEPARATOR = "recordSeparator";
    private static final String LOG_SOURCE = "KonductorConfig";
    private String lineFeed;
    private String recordSeparator;
    private boolean streamingEnabled = false;

    KonductorConfig() {
    }

    void enableStreaming(String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Streaming record separator and line feed shall not be null.");
        }
        this.streamingEnabled = true;
        this.recordSeparator = str;
        this.lineFeed = str2;
    }

    boolean isStreamingEnabled() {
        return this.streamingEnabled;
    }

    String getRecordSeparator() {
        return this.recordSeparator;
    }

    String getLineFeed() {
        return this.lineFeed;
    }

    Map<String, Object> toObjectMap() {
        HashMap map = new HashMap();
        map.put(JSON_KEY_STREAMING_ENABLED, Boolean.valueOf(this.streamingEnabled));
        if (this.streamingEnabled) {
            map.put(JSON_KEY_STREAMING_RECORD_SEPARATOR, this.recordSeparator);
            map.put(JSON_KEY_STREAMING_LINE_FEED, this.lineFeed);
        }
        HashMap map2 = new HashMap();
        map2.put(JSON_KEY_STREAMING, map);
        return map2;
    }

    static KonductorConfig fromJsonRequest(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            JSONObject jSONObjectOptJSONObject3 = new JSONObject(str).optJSONObject("meta");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(JSON_KEY_GATEWAY)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(JSON_KEY_STREAMING)) == null) {
                return null;
            }
            KonductorConfig konductorConfig = new KonductorConfig();
            konductorConfig.streamingEnabled = jSONObjectOptJSONObject2.optBoolean(JSON_KEY_STREAMING_ENABLED);
            konductorConfig.recordSeparator = jSONObjectOptJSONObject2.optString(JSON_KEY_STREAMING_RECORD_SEPARATOR);
            konductorConfig.lineFeed = jSONObjectOptJSONObject2.optString(JSON_KEY_STREAMING_LINE_FEED);
            return konductorConfig;
        } catch (Exception unused) {
            Log.debug("Edge", LOG_SOURCE, "Failed to read KonductorConfig from json request.", new Object[0]);
            return null;
        }
    }
}
