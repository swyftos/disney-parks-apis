package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventCoder;
import com.adobe.marketing.mobile.services.DataEntity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
final class IdentityHit {
    private static final String EVENT = "EVENT";
    private static final String URL = "URL";
    private final Event event;
    private final String url;

    IdentityHit(String str, Event event) {
        this.url = str;
        this.event = event;
    }

    String getUrl() {
        return this.url;
    }

    Event getEvent() {
        return this.event;
    }

    DataEntity toDataEntity() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(URL, this.url);
            jSONObject.put(EVENT, EventCoder.encode(this.event));
            return new DataEntity(JSONObjectInstrumentation.toString(jSONObject));
        } catch (JSONException unused) {
            return null;
        }
    }

    static IdentityHit fromDataEntity(DataEntity dataEntity) {
        if (dataEntity == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(dataEntity.getData());
            return new IdentityHit(jSONObject.getString(URL), EventCoder.decode(jSONObject.getString(EVENT)));
        } catch (JSONException unused) {
            return null;
        }
    }
}
