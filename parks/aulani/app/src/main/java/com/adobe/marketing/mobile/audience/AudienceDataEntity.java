package com.adobe.marketing.mobile.audience;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventCoder;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.Log;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(EVENT_KEY, new JSONObject(EventCoder.encode(this.event)));
            jSONObject.put("url", this.url);
            jSONObject.put(TIMEOUT_KEY, this.timeoutSec);
            String uniqueIdentifier = this.event.getUniqueIdentifier();
            Date date = new Date(this.event.getTimestamp());
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            return new DataEntity(uniqueIdentifier, date, string);
        } catch (JSONException e) {
            Log.debug("Audience", LOG_SOURCE, "Failed to serialize AudienceDataEntity to DataEntity: " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    static AudienceDataEntity fromDataEntity(DataEntity dataEntity) {
        String string;
        String data = dataEntity.getData();
        if (data != null && !data.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                String string2 = jSONObject.has("url") ? jSONObject.getString("url") : null;
                int i = jSONObject.has(TIMEOUT_KEY) ? jSONObject.getInt(TIMEOUT_KEY) : 2;
                JSONObject jSONObject2 = jSONObject.getJSONObject(EVENT_KEY);
                if (jSONObject2 instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string = jSONObject2.toString();
                }
                return new AudienceDataEntity(EventCoder.decode(string), string2, i);
            } catch (IllegalArgumentException | JSONException e) {
                Log.debug("Audience", LOG_SOURCE, "Failed to deserialize DataEntity to AudienceDataEntity: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
        return null;
    }
}
