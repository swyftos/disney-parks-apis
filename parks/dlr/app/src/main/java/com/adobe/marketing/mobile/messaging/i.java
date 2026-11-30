package com.adobe.marketing.mobile.messaging;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Deprecated
public class i implements m0 {
    private Object a;
    private f b;
    private int c;
    private int d;
    private Map<String, Object> e;

    i(JSONObject jSONObject) {
        try {
            f fVarFromString = f.fromString(jSONObject.optString("contentType"));
            this.b = fVarFromString;
            if (fVarFromString.equals(f.APPLICATION_JSON)) {
                this.a = ae.g.e(jSONObject.getJSONObject("content"));
            } else {
                this.a = jSONObject.getString("content");
            }
            this.c = jSONObject.optInt("publishedDate");
            this.d = jSONObject.optInt("expiryDate");
            this.e = ae.g.e(jSONObject.optJSONObject("meta"));
        } catch (JSONException e) {
            ld.t.e("Messaging", "FeedItemSchemaData", "Exception occurred creating FeedItemSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }
}
