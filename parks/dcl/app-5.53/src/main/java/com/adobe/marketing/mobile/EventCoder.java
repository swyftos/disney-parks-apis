package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class EventCoder {
    private static final String DATA = "data";
    private static final String MASK = "mask";
    private static final String NAME = "name";
    private static final String PARENT_ID = "parentId";
    private static final String RESPONSE_ID = "responseId";
    private static final String SOURCE = "source";
    private static final String TIMESTAMP = "timestamp";
    private static final String TYPE = "type";
    private static final String UUID = "uuid";

    private EventCoder() {
    }

    public static Event decode(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = optString(jSONObject, NAME, null);
            String strOptString2 = optString(jSONObject, "uuid", null);
            String strOptString3 = optString(jSONObject, SOURCE, null);
            String strOptString4 = optString(jSONObject, "type", null);
            Map<String, Object> map = JSONUtils.toMap(jSONObject.optJSONObject(DATA));
            long jOptLong = jSONObject.optLong("timestamp", 0L);
            String strOptString5 = optString(jSONObject, RESPONSE_ID, null);
            String strOptString6 = optString(jSONObject, PARENT_ID, null);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MASK);
            return new Event.Builder(strOptString, strOptString4, strOptString3, jSONArrayOptJSONArray != null ? (String[]) JSONUtils.toList(jSONArrayOptJSONArray).toArray(new String[0]) : null).setUniqueIdentifier(strOptString2).setTimestamp(jOptLong).setEventData(map).setResponseId(strOptString5).setParentId(strOptString6).build();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String encode(Event event) {
        if (event == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NAME, event.getName());
            jSONObject.put("type", event.getType());
            jSONObject.put(SOURCE, event.getSource());
            jSONObject.put("uuid", event.getUniqueIdentifier());
            jSONObject.put("timestamp", event.getTimestamp());
            jSONObject.put(DATA, JSONObject.wrap(event.getEventData()));
            jSONObject.put(RESPONSE_ID, event.getResponseID());
            jSONObject.put(PARENT_ID, event.getParentID());
            jSONObject.put(MASK, JSONObject.wrap(event.getMask()));
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static String optString(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }
}
