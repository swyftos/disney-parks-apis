package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class StoreResponsePayload {
    private static final String LOG_SOURCE = "StoreResponsePayload";
    private long expiryTimestampMilliseconds;
    private final String key;
    private final Integer maxAgeSeconds;
    private final String value;

    private StoreResponsePayload(String str, String str2, Integer num) {
        this.key = str;
        this.value = str2;
        this.maxAgeSeconds = num;
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, num.intValue());
        this.expiryTimestampMilliseconds = calendar.getTimeInMillis();
    }

    boolean isExpired() {
        return Calendar.getInstance().getTimeInMillis() >= this.expiryTimestampMilliseconds;
    }

    JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.key);
            jSONObject.put("value", this.value);
            jSONObject.put("maxAge", this.maxAgeSeconds);
            jSONObject.put("expiryDate", this.expiryTimestampMilliseconds);
            return jSONObject;
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Failed to create the json object from payload: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static StoreResponsePayload fromJsonObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            Log.debug("Edge", LOG_SOURCE, "Failed to create the payload from the map, StoreResponsePayload is null or empty", new Object[0]);
            return null;
        }
        try {
            String string = jSONObject.getString("key");
            String string2 = jSONObject.getString("value");
            int iOptInt = jSONObject.optInt("maxAge", Integer.MIN_VALUE);
            long jOptLong = jSONObject.optLong("expiryDate", Long.MIN_VALUE);
            if (string == null) {
                Log.debug("Edge", LOG_SOURCE, "Failed to create the payload from payload json object, key does not exist in the payload", new Object[0]);
                return null;
            }
            if (string2 == null) {
                Log.debug("Edge", LOG_SOURCE, "Failed to create the payload from payload json object, value does not exist in the payload", new Object[0]);
                return null;
            }
            if (iOptInt == Integer.MIN_VALUE) {
                Log.debug("Edge", LOG_SOURCE, "Failed to create the payload from payload json object, maxAge does not exist in the payload", new Object[0]);
                return null;
            }
            StoreResponsePayload storeResponsePayload = new StoreResponsePayload(string, string2, Integer.valueOf(iOptInt));
            if (jOptLong != Long.MIN_VALUE) {
                storeResponsePayload.expiryTimestampMilliseconds = jOptLong;
            }
            return storeResponsePayload;
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Failed to create the json object from payload: %s", e.getLocalizedMessage());
            return null;
        }
    }

    String getKey() {
        return this.key;
    }

    String getValue() {
        return this.value;
    }

    Integer getMaxAge() {
        return this.maxAgeSeconds;
    }

    long getExpiryDate() {
        return this.expiryTimestampMilliseconds;
    }
}
