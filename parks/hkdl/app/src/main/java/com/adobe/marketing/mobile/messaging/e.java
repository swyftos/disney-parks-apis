package com.adobe.marketing.mobile.messaging;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e implements m0 {
    j0 a;
    private Object b;
    private f c;
    private int d;
    private int e;
    private Map<String, Object> f;

    e(JSONObject jSONObject) {
        try {
            f fVarFromString = f.fromString(jSONObject.optString("contentType"));
            this.c = fVarFromString;
            if (fVarFromString.equals(f.APPLICATION_JSON)) {
                this.b = td.g.e(jSONObject.getJSONObject("content"));
            } else {
                this.b = jSONObject.getString("content");
            }
            this.d = jSONObject.optInt("publishedDate");
            this.e = jSONObject.optInt("expiryDate");
            this.f = td.g.e(jSONObject.optJSONObject("meta"));
        } catch (JSONException e) {
            ed.t.e("Messaging", "ContentCardSchemaData", "Exception occurred creating FeedItemSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    public Map<String, Object> a() {
        return this.f;
    }
}
