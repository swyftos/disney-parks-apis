package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
final class EdgeDataEntity {
    private static final String CONFIGURATION_KEY = "configuration";
    private static final String EVENT_KEY = "event";
    private static final String IDENTITY_MAP_KEY = "identityMap";
    private static final String LOG_SOURCE = "EdgeDataEntity";
    private final Map<String, Object> configuration;
    private final Event event;
    private final Map<String, Object> identityMap;

    EdgeDataEntity(Event event, Map<String, Object> map, Map<String, Object> map2) {
        if (event == null) {
            throw new IllegalArgumentException();
        }
        this.event = event;
        this.configuration = map == null ? Collections.EMPTY_MAP : Utils.deepCopy(map);
        this.identityMap = map2 == null ? Collections.EMPTY_MAP : Utils.deepCopy(map2);
    }

    EdgeDataEntity(Event event) {
        this(event, null, null);
    }

    Event getEvent() {
        return this.event;
    }

    Map<String, Object> getConfiguration() {
        return Collections.unmodifiableMap(this.configuration);
    }

    Map<String, Object> getIdentityMap() {
        return Collections.unmodifiableMap(this.identityMap);
    }

    DataEntity toDataEntity() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", new JSONObject(EventCoder.encode(this.event)));
            jSONObject.put(CONFIGURATION_KEY, new JSONObject(this.configuration));
            jSONObject.put(IDENTITY_MAP_KEY, new JSONObject(this.identityMap));
            return new DataEntity(this.event.getUniqueIdentifier(), new Date(this.event.getTimestamp()), JSONObjectInstrumentation.toString(jSONObject));
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Failed to serialize EdgeDataEntity to DataEntity: " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    static EdgeDataEntity fromDataEntity(DataEntity dataEntity) {
        String data = dataEntity.getData();
        if (data != null && !data.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                Map map = jSONObject.has(CONFIGURATION_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(CONFIGURATION_KEY)) : null;
                Map map2 = jSONObject.has(IDENTITY_MAP_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(IDENTITY_MAP_KEY)) : null;
                JSONObject jSONObject2 = jSONObject.getJSONObject("event");
                return new EdgeDataEntity(EventCoder.decode(jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)), map, map2);
            } catch (IllegalArgumentException | JSONException e) {
                Log.debug("Edge", LOG_SOURCE, "Failed to deserialize DataEntity to EdgeDataEntity: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
        return null;
    }
}
