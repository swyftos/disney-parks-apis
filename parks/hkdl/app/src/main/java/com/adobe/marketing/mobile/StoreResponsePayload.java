package com.adobe.marketing.mobile;

import ed.t;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class StoreResponsePayload {
    private final String a;
    private final String b;
    private final Integer c;
    private long d;

    private StoreResponsePayload(String str, String str2, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = num;
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, num.intValue());
        this.d = calendar.getTimeInMillis();
    }

    static StoreResponsePayload a(JSONObject jSONObject) {
        if (jSONObject == null) {
            t.a("Edge", "StoreResponsePayload", "Failed to create the payload from the map, StoreResponsePayload is null or empty", new Object[0]);
            return null;
        }
        try {
            String string = jSONObject.getString("key");
            String string2 = jSONObject.getString("value");
            int iOptInt = jSONObject.optInt("maxAge", Integer.MIN_VALUE);
            long jOptLong = jSONObject.optLong("expiryDate", Long.MIN_VALUE);
            if (string == null) {
                t.a("Edge", "StoreResponsePayload", "Failed to create the payload from payload json object, key does not exist in the payload", new Object[0]);
                return null;
            }
            if (string2 == null) {
                t.a("Edge", "StoreResponsePayload", "Failed to create the payload from payload json object, value does not exist in the payload", new Object[0]);
                return null;
            }
            if (iOptInt == Integer.MIN_VALUE) {
                t.a("Edge", "StoreResponsePayload", "Failed to create the payload from payload json object, maxAge does not exist in the payload", new Object[0]);
                return null;
            }
            StoreResponsePayload storeResponsePayload = new StoreResponsePayload(string, string2, Integer.valueOf(iOptInt));
            if (jOptLong != Long.MIN_VALUE) {
                storeResponsePayload.d = jOptLong;
            }
            return storeResponsePayload;
        } catch (JSONException e) {
            t.a("Edge", "StoreResponsePayload", "Failed to create the json object from payload: %s", e.getLocalizedMessage());
            return null;
        }
    }

    String b() {
        return this.a;
    }

    Integer c() {
        return this.c;
    }

    boolean d() {
        return Calendar.getInstance().getTimeInMillis() >= this.d;
    }

    JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.a);
            jSONObject.put("value", this.b);
            jSONObject.put("maxAge", this.c);
            jSONObject.put("expiryDate", this.d);
            return jSONObject;
        } catch (JSONException e) {
            t.a("Edge", "StoreResponsePayload", "Failed to create the json object from payload: %s", e.getLocalizedMessage());
            return null;
        }
    }
}
