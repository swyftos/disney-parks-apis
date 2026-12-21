package com.adobe.marketing.mobile.audience;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventCoder;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class AudienceDataEntity {
    private static final String EVENT_KEY = "event";
    private static final String LOG_SOURCE = "AudienceDataEntity";
    private static final String TIMEOUT_KEY = "timeoutSec";
    private static final String URL_KEY = "url";
    private final Event event;
    private final int timeoutSec;
    private final String url;

    AudienceDataEntity(Event event, String str, int i) throws IllegalArgumentException {
        if (event == null) {
            throw new IllegalArgumentException();
        }
        this.event = event;
        this.url = str;
        this.timeoutSec = i;
    }

    Event getEvent() {
        return this.event;
    }

    String getUrl() {
        return this.url;
    }

    int getTimeoutSec() {
        return this.timeoutSec;
    }

    DataEntity toDataEntity() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", new JSONObject(EventCoder.encode(this.event)));
            jSONObject.put("url", this.url);
            jSONObject.put(TIMEOUT_KEY, this.timeoutSec);
            return new DataEntity(this.event.getUniqueIdentifier(), new Date(this.event.getTimestamp()), JSONObjectInstrumentation.toString(jSONObject));
        } catch (JSONException e) {
            Log.debug("Audience", LOG_SOURCE, "Failed to serialize AudienceDataEntity to DataEntity: " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    static AudienceDataEntity fromDataEntity(DataEntity dataEntity) {
        String data = dataEntity.getData();
        if (data != null && !data.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                String string = jSONObject.has("url") ? jSONObject.getString("url") : null;
                int i = jSONObject.has(TIMEOUT_KEY) ? jSONObject.getInt(TIMEOUT_KEY) : 2;
                JSONObject jSONObject2 = jSONObject.getJSONObject("event");
                return new AudienceDataEntity(EventCoder.decode(jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)), string, i);
            } catch (IllegalArgumentException | JSONException e) {
                Log.debug("Audience", LOG_SOURCE, "Failed to deserialize DataEntity to AudienceDataEntity: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
        return null;
    }
}
