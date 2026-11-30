package com.adobe.marketing.mobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class EventCoder {
    private EventCoder() {
    }

    public static Event a(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strC = c(jSONObject, "name", null);
            String strC2 = c(jSONObject, "uuid", null);
            String strC3 = c(jSONObject, "source", null);
            String strC4 = c(jSONObject, "type", null);
            Map<String, Object> mapE = td.g.e(jSONObject.optJSONObject("data"));
            long jOptLong = jSONObject.optLong("timestamp", 0L);
            String strC5 = c(jSONObject, "responseId", null);
            String strC6 = c(jSONObject, "parentId", null);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mask");
            return new Event.Builder(strC, strC4, strC3, jSONArrayOptJSONArray != null ? (String[]) td.g.d(jSONArrayOptJSONArray).toArray(new String[0]) : null).h(strC2).g(jOptLong).d(mapE).f(strC5).e(strC6).a();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String b(Event event) {
        if (event == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", event.q());
            jSONObject.put("type", event.w());
            jSONObject.put("source", event.t());
            jSONObject.put("uuid", event.x());
            jSONObject.put("timestamp", event.u());
            jSONObject.put("data", JSONObject.wrap(event.o()));
            jSONObject.put("responseId", event.s());
            jSONObject.put("parentId", event.r());
            jSONObject.put("mask", JSONObject.wrap(event.p()));
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static String c(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }
}
