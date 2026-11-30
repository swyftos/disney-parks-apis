package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class EdgeEventHandle {
    private final int a;
    private final String b;
    private final List<Map<String, Object>> c;

    EdgeEventHandle(JSONObject jSONObject) throws IllegalArgumentException {
        if (jSONObject == null) {
            throw new IllegalArgumentException("The Event handle cannot be null");
        }
        String strOptString = jSONObject.optString("type");
        this.b = m.a(strOptString) ? null : strOptString;
        this.a = jSONObject.optInt("eventIndex", 0);
        this.c = Utils.c(jSONObject.optJSONArray("payload"));
    }

    int a() {
        return this.a;
    }

    public List<Map<String, Object>> b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    Map<String, Object> d() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str != null) {
            map.put("type", str);
        }
        List<Map<String, Object>> list = this.c;
        if (list != null) {
            map.put("payload", Utils.a(list));
        }
        return map;
    }

    public String toString() {
        Map<String, Object> mapD = d();
        return mapD != null ? mapD.toString() : "";
    }
}
