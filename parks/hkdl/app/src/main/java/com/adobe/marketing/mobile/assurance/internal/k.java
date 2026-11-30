package com.adobe.marketing.mobile.assurance.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class k {
    private static final AtomicInteger h = new AtomicInteger(0);
    final String a;
    final String b;
    final String c;
    final Map<String, Object> d;
    final Map<String, Object> e;
    final long f;
    final int g;

    k(String str, Map<String, Object> map) {
        this("com.adobe.griffon.mobile", str, null, map, System.currentTimeMillis());
    }

    HashMap<String, Object> a() {
        Map<String, Object> map;
        if ("control".equals(this.c) && (map = this.e) != null && !map.isEmpty() && this.e.containsKey("detail") && (this.e.get("detail") instanceof HashMap)) {
            return (HashMap) this.e.get("detail");
        }
        return null;
    }

    String b() {
        Map<String, Object> map;
        if ("control".equals(this.c) && (map = this.e) != null && !map.isEmpty() && this.e.containsKey("type") && (this.e.get("type") instanceof String)) {
            return (String) this.e.get("type");
        }
        return null;
    }

    String c() {
        return this.c;
    }

    String d() {
        HashMap map = new HashMap();
        map.put("eventID", this.a);
        map.put("vendor", this.b);
        map.put("type", this.c);
        map.put("timestamp", Long.valueOf(this.f));
        map.put("eventNumber", Integer.valueOf(this.g));
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            map.put("metadata", map2);
        }
        Map<String, Object> map3 = this.e;
        if (map3 != null) {
            map.put("payload", map3);
        }
        return JSONObjectInstrumentation.toString(new JSONObject(map));
    }

    Map<String, Object> e() {
        return this.e;
    }

    String f() {
        return this.b;
    }

    k(String str, String str2, Map<String, Object> map, Map<String, Object> map2, long j) {
        this(UUID.randomUUID().toString(), str, str2, map, map2, j, h.addAndGet(1));
    }

    private k(String str, String str2, String str3, Map<String, Object> map, Map<String, Object> map2, long j, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = map;
        this.e = map2;
        this.f = j;
        this.g = i;
    }

    k(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.a = jSONObject.getString("eventID");
        this.b = jSONObject.getString("vendor");
        this.c = jSONObject.getString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("metadata");
        if (jSONObjectOptJSONObject != null) {
            this.d = td.g.e(jSONObjectOptJSONObject);
        } else {
            this.d = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("payload");
        if (jSONObjectOptJSONObject2 != null) {
            this.e = td.g.e(jSONObjectOptJSONObject2);
        } else {
            this.e = null;
        }
        this.f = jSONObject.optLong("timestamp", System.currentTimeMillis());
        this.g = jSONObject.optInt("eventNumber", h.addAndGet(1));
    }
}
