package com.adobe.marketing.mobile.messaging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class k implements m0 {
    private Object a;
    private f b;
    private int c;
    private int d;
    private Map<String, Object> e;
    private Map<String, Object> f;
    private Map<String, Object> g;
    private List<String> h;

    k(JSONObject jSONObject) {
        this.a = null;
        this.b = null;
        this.c = 0;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        try {
            String strOptString = jSONObject.optString("contentType");
            if (td.m.a(strOptString)) {
                this.b = f.fromString(strOptString);
                return;
            }
            f fVarFromString = f.fromString(strOptString);
            this.b = fVarFromString;
            if (fVarFromString.equals(f.APPLICATION_JSON)) {
                try {
                    this.a = td.g.e(jSONObject.getJSONObject("content"));
                } catch (JSONException unused) {
                    this.a = td.g.d(jSONObject.getJSONArray("content"));
                }
            } else {
                this.a = jSONObject.getString("content");
            }
            this.c = jSONObject.optInt("publishedDate");
            this.d = jSONObject.optInt("expiryDate");
            this.e = td.g.e(jSONObject.optJSONObject("meta"));
            this.f = td.g.e(jSONObject.optJSONObject("mobileParameters"));
            this.g = td.g.e(jSONObject.optJSONObject("webParameters"));
            List<Object> listD = td.g.d(jSONObject.optJSONArray("remoteAssets"));
            if (y.d(listD)) {
                return;
            }
            this.h = new ArrayList();
            Iterator<Object> it = listD.iterator();
            while (it.hasNext()) {
                this.h.add(it.next().toString());
            }
        } catch (JSONException e) {
            ed.t.e("Messaging", "InAppSchemaData", "Exception occurred creating InAppSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    public Object a() {
        return this.a;
    }

    public Map<String, Object> b() {
        return this.e;
    }

    public Map<String, Object> c() {
        return this.f;
    }
}
