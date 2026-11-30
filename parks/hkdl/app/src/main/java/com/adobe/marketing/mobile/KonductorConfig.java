package com.adobe.marketing.mobile;

import ed.t;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class KonductorConfig {
    private boolean a = false;
    private String b;
    private String c;

    KonductorConfig() {
    }

    static KonductorConfig b(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            JSONObject jSONObjectOptJSONObject3 = new JSONObject(str).optJSONObject("meta");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("konductorConfig")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("streaming")) == null) {
                return null;
            }
            KonductorConfig konductorConfig = new KonductorConfig();
            konductorConfig.a = jSONObjectOptJSONObject2.optBoolean("enabled");
            konductorConfig.b = jSONObjectOptJSONObject2.optString("recordSeparator");
            konductorConfig.c = jSONObjectOptJSONObject2.optString("lineFeed");
            return konductorConfig;
        } catch (Exception unused) {
            t.a("Edge", "KonductorConfig", "Failed to read KonductorConfig from json request.", new Object[0]);
            return null;
        }
    }

    void a(String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Streaming record separator and line feed shall not be null.");
        }
        this.a = true;
        this.b = str;
        this.c = str2;
    }

    String c() {
        return this.c;
    }

    String d() {
        return this.b;
    }

    boolean e() {
        return this.a;
    }

    Map<String, Object> f() {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.valueOf(this.a));
        if (this.a) {
            map.put("recordSeparator", this.b);
            map.put("lineFeed", this.c);
        }
        HashMap map2 = new HashMap();
        map2.put("streaming", map);
        return map2;
    }
}
