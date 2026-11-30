package com.adobe.marketing.mobile.messaging;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class m implements m0 {
    private Object a;
    private f b;

    m(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        try {
            String strOptString = jSONObject.optString("format");
            if (td.m.a(strOptString)) {
                this.b = f.APPLICATION_JSON;
            } else {
                this.b = f.fromString(strOptString);
            }
            try {
                this.a = td.g.e(jSONObject.getJSONObject("content"));
            } catch (JSONException unused) {
                this.a = td.g.d(jSONObject.getJSONArray("content"));
            }
        } catch (JSONException e) {
            ed.t.e("Messaging", "JsonContentSchemaData", "Exception occurred creating HtmlContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }
}
