package com.adobe.marketing.mobile.messaging;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class m implements m0 {
    private Object a;
    private f b;

    m(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        try {
            String strOptString = jSONObject.optString("format");
            if (ae.m.a(strOptString)) {
                this.b = f.APPLICATION_JSON;
            } else {
                this.b = f.fromString(strOptString);
            }
            try {
                this.a = ae.g.e(jSONObject.getJSONObject("content"));
            } catch (JSONException unused) {
                this.a = ae.g.d(jSONObject.getJSONArray("content"));
            }
        } catch (JSONException e) {
            ld.t.e("Messaging", "JsonContentSchemaData", "Exception occurred creating HtmlContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }
}
