package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        this.configuration = map == null ? Collections.emptyMap() : Utils.deepCopy(map);
        this.identityMap = map2 == null ? Collections.emptyMap() : Utils.deepCopy(map2);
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
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(EVENT_KEY, new JSONObject(EventCoder.encode(this.event)));
            jSONObject.put(CONFIGURATION_KEY, new JSONObject(this.configuration));
            jSONObject.put(IDENTITY_MAP_KEY, new JSONObject(this.identityMap));
            String uniqueIdentifier = this.event.getUniqueIdentifier();
            Date date = new Date(this.event.getTimestamp());
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            return new DataEntity(uniqueIdentifier, date, string);
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Failed to serialize EdgeDataEntity to DataEntity: " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    static EdgeDataEntity fromDataEntity(DataEntity dataEntity) {
        String string;
        String data = dataEntity.getData();
        if (data != null && !data.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                Map<String, Object> map = jSONObject.has(CONFIGURATION_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(CONFIGURATION_KEY)) : null;
                Map<String, Object> map2 = jSONObject.has(IDENTITY_MAP_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(IDENTITY_MAP_KEY)) : null;
                JSONObject jSONObject2 = jSONObject.getJSONObject(EVENT_KEY);
                if (jSONObject2 instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = jSONObject2.toString();
                }
                return new EdgeDataEntity(EventCoder.decode(string), map, map2);
            } catch (IllegalArgumentException | JSONException e) {
                Log.debug("Edge", LOG_SOURCE, "Failed to deserialize DataEntity to EdgeDataEntity: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
        return null;
    }
}
