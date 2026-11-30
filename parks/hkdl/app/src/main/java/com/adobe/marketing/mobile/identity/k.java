package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventCoder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class k {
    private final String a;
    private final Event b;

    k(String str, Event event) {
        this.a = str;
        this.b = event;
    }

    static k a(ed.d dVar) {
        if (dVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(dVar.a());
            return new k(jSONObject.getString("URL"), EventCoder.a(jSONObject.getString("EVENT")));
        } catch (JSONException unused) {
            return null;
        }
    }

    Event b() {
        return this.b;
    }

    String c() {
        return this.a;
    }

    ed.d d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("URL", this.a);
            jSONObject.put("EVENT", EventCoder.b(this.b));
            return new ed.d(JSONObjectInstrumentation.toString(jSONObject));
        } catch (JSONException unused) {
            return null;
        }
    }
}
