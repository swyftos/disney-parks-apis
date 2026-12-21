package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
final class AssuranceEvent {
    private static final AtomicInteger ASSURANCE_EVENT_SEQUENCE_COUNTER = new AtomicInteger(0);
    final String eventID;
    final int eventNumber;
    final Map<String, Object> metadata;
    final Map<String, Object> payload;
    final long timestamp;
    final String type;
    final String vendor;

    AssuranceEvent(String str, Map<String, Object> map) {
        this(AssuranceConstants.VENDOR_ASSURANCE_MOBILE, str, null, map, System.currentTimeMillis());
    }

    AssuranceEvent(String str, String str2, Map<String, Object> map, Map<String, Object> map2, long j) {
        this(UUID.randomUUID().toString(), str, str2, map, map2, j, ASSURANCE_EVENT_SEQUENCE_COUNTER.addAndGet(1));
    }

    private AssuranceEvent(String str, String str2, String str3, Map<String, Object> map, Map<String, Object> map2, long j, int i) {
        this.eventID = str;
        this.vendor = str2;
        this.type = str3;
        this.metadata = map;
        this.payload = map2;
        this.timestamp = j;
        this.eventNumber = i;
    }

    AssuranceEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.eventID = jSONObject.getString(AssuranceConstants.AssuranceEventKeys.EVENT_ID);
        this.vendor = jSONObject.getString(AssuranceConstants.AssuranceEventKeys.VENDOR);
        this.type = jSONObject.getString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("metadata");
        if (jSONObjectOptJSONObject != null) {
            this.metadata = JSONUtils.toMap(jSONObjectOptJSONObject);
        } else {
            this.metadata = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        if (jSONObjectOptJSONObject2 != null) {
            this.payload = JSONUtils.toMap(jSONObjectOptJSONObject2);
        } else {
            this.payload = null;
        }
        this.timestamp = jSONObject.optLong(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, System.currentTimeMillis());
        this.eventNumber = jSONObject.optInt(AssuranceConstants.AssuranceEventKeys.EVENT_NUMBER, ASSURANCE_EVENT_SEQUENCE_COUNTER.addAndGet(1));
    }

    String getJSONRepresentation() {
        HashMap map = new HashMap();
        map.put(AssuranceConstants.AssuranceEventKeys.EVENT_ID, this.eventID);
        map.put(AssuranceConstants.AssuranceEventKeys.VENDOR, this.vendor);
        map.put("type", this.type);
        map.put(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, Long.valueOf(this.timestamp));
        map.put(AssuranceConstants.AssuranceEventKeys.EVENT_NUMBER, Integer.valueOf(this.eventNumber));
        Map<String, Object> map2 = this.metadata;
        if (map2 != null) {
            map.put("metadata", map2);
        }
        Map<String, Object> map3 = this.payload;
        if (map3 != null) {
            map.put(AssuranceConstants.AssuranceEventKeys.PAYLOAD, map3);
        }
        return JSONObjectInstrumentation.toString(new JSONObject(map));
    }

    String getControlType() {
        Map<String, Object> map;
        if (AssuranceConstants.AssuranceEventType.CONTROL.equals(this.type) && (map = this.payload) != null && !map.isEmpty() && this.payload.containsKey("type") && (this.payload.get("type") instanceof String)) {
            return (String) this.payload.get("type");
        }
        return null;
    }

    HashMap<String, Object> getControlDetail() {
        Map<String, Object> map;
        if (AssuranceConstants.AssuranceEventType.CONTROL.equals(this.type) && (map = this.payload) != null && !map.isEmpty() && this.payload.containsKey("detail") && (this.payload.get("detail") instanceof HashMap)) {
            return (HashMap) this.payload.get("detail");
        }
        return null;
    }

    String getVendor() {
        return this.vendor;
    }

    Map<String, Object> getMetadata() {
        return this.metadata;
    }

    Map<String, Object> getPayload() {
        return this.payload;
    }

    String getEventType() {
        return this.type;
    }
}
