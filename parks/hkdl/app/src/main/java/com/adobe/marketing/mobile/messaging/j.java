package com.adobe.marketing.mobile.messaging;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class j implements m0 {
    private String a;
    private f b;

    j(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        try {
            String strOptString = jSONObject.optString("format");
            if (td.m.a(strOptString)) {
                this.b = f.TEXT_HTML;
            } else {
                this.b = f.fromString(strOptString);
            }
            this.a = jSONObject.getString("content");
        } catch (JSONException e) {
            ed.t.e("Messaging", "HtmlContentSchemaData", "Exception occurred creating HtmlContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }
}
