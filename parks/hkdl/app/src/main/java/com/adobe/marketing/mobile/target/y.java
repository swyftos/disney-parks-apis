package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class y {
    private static final List<String> k = Arrays.asList("name", "metrics");
    private final ed.v a;
    private final Map<String, JSONObject> b = new HashMap();
    private final Map<String, JSONObject> c = new HashMap();
    private final List<JSONObject> d = new ArrayList();
    private Map<String, Object> e = null;
    private String f;
    private String g;
    private String h;
    private String i;
    private long j;

    y(ed.v vVar) {
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = 0L;
        this.a = vVar;
        if (vVar == null) {
            ed.t.f("Target", "TargetState", "Unable to initialize TargetState, datastore is null", new Object[0]);
            return;
        }
        this.f = vVar.getString("TNT_ID", "");
        this.g = vVar.getString("THIRD_PARTY_ID", "");
        this.h = vVar.getString("EDGE_HOST", "");
        this.i = vVar.getString("SESSION_ID", "");
        this.j = vVar.getLong("SESSION_TIMESTAMP", 0L);
    }

    private boolean u() {
        long jH = td.n.h();
        long j = this.j;
        return j > 0 && jH - j > ((long) o());
    }

    void A(String str) {
        String str2 = this.h;
        if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
            ed.t.a("Target", "TargetState", "updateEdgeHost - Data store is not updated as the provided edge host is same as the existing edgeHost", new Object[0]);
            return;
        }
        this.h = str;
        if (this.a != null) {
            if (td.m.a(str)) {
                this.a.remove("EDGE_HOST");
            } else {
                this.a.setString("EDGE_HOST", this.h);
            }
        }
    }

    void B(String str) {
        this.i = str;
        if (this.a != null) {
            if (td.m.a(str)) {
                ed.t.e("Target", "TargetState", "updateSessionId - Attempting to remove the session id", new Object[0]);
                this.a.remove("SESSION_ID");
            } else {
                ed.t.e("Target", "TargetState", "updateSessionId - Attempting to update the session id", new Object[0]);
                this.a.setString("SESSION_ID", str);
            }
        }
    }

    void C(boolean z) {
        if (z) {
            this.j = 0L;
            if (this.a != null) {
                ed.t.e("Target", "TargetState", "updateSessionTimestamp - Attempting to remove the session timestamp", new Object[0]);
                this.a.remove("SESSION_TIMESTAMP");
                return;
            }
            return;
        }
        this.j = td.n.h();
        if (this.a != null) {
            ed.t.e("Target", "TargetState", "updateSessionTimestamp - Attempting to update the session timestamp", new Object[0]);
            this.a.setLong("SESSION_TIMESTAMP", this.j);
        }
    }

    void D(String str) {
        this.g = str;
        if (this.a == null) {
            ed.t.a("Target", "setTntIsetThirdPartyIddInternal - Failed to persist thirdPartyId, %s", "Data store is not available.", new Object[0]);
        } else if (td.m.a(str)) {
            ed.t.a("Target", "TargetState", "setThirdPartyId - Removed thirdPartyId from the data store, provided thirdPartyId value is null or empty.", new Object[0]);
            this.a.remove("THIRD_PARTY_ID");
        } else {
            ed.t.a("Target", "setThirdPartyId - Persisted new thirdPartyId (%s) in the data store.", this.g, new Object[0]);
            this.a.setString("THIRD_PARTY_ID", this.g);
        }
    }

    void E(String str) {
        this.f = str;
        if (this.a == null) {
            ed.t.a("Target", "setTntIdInternal - Failed to persist tntID, %s", "Data store is not available.", new Object[0]);
        } else if (td.m.a(str)) {
            ed.t.a("Target", "TargetState", "setTntIdInternal - Removed tntId from the data store, provided tntId value is null or empty.", new Object[0]);
            this.a.remove("TNT_ID");
        } else {
            ed.t.a("Target", "setTntIdInternal - Persisted new tntId (%s) in the data store.", str, new Object[0]);
            this.a.setString("TNT_ID", str);
        }
    }

    void a(JSONObject jSONObject) {
        if (td.g.c(jSONObject)) {
            return;
        }
        this.d.add(jSONObject);
    }

    void b() {
        this.d.clear();
    }

    void c() {
        this.b.clear();
    }

    Map<String, Object> d() {
        HashMap map = new HashMap();
        if (!td.m.a(this.f)) {
            map.put("tntid", this.f);
        }
        if (!td.m.a(this.g)) {
            map.put("thirdpartyid", this.g);
        }
        return map;
    }

    String e() {
        return td.b.q(this.e, "target.clientCode", "");
    }

    String f() {
        ed.v vVar;
        if (u()) {
            ed.t.a("Target", "TargetState", "getEdgeHost - Resetting edge host to null as session id expired.", new Object[0]);
            A(null);
        } else if (td.m.a(this.h) && (vVar = this.a) != null) {
            this.h = vVar.getString("EDGE_HOST", null);
        }
        return this.h;
    }

    long g() {
        return td.b.p(this.e, "target.environmentId", 0L);
    }

    Map<String, JSONObject> h() {
        return this.c;
    }

    MobilePrivacyStatus i() {
        return MobilePrivacyStatus.fromString(td.b.q(this.e, "global.privacy", MobilePrivacyStatus.UNKNOWN.getValue()));
    }

    int j() {
        return td.b.o(this.e, "target.timeout", 2);
    }

    List<JSONObject> k() {
        return this.d;
    }

    Map<String, JSONObject> l() {
        return this.b;
    }

    String m() {
        return td.b.q(this.e, "target.propertyToken", "");
    }

    String n() {
        if (td.m.a(this.i) || u()) {
            String string = UUID.randomUUID().toString();
            this.i = string;
            ed.v vVar = this.a;
            if (vVar != null) {
                vVar.setString("SESSION_ID", string);
            }
            C(false);
        }
        return this.i;
    }

    int o() {
        return td.b.o(this.e, "target.sessionTimeout", 1800);
    }

    Map<String, Object> p() {
        return this.e;
    }

    String q() {
        return td.b.q(this.e, "target.server", "");
    }

    String r() {
        return this.g;
    }

    String s() {
        return this.f;
    }

    boolean t() {
        return td.b.l(this.e, "target.previewEnabled", true);
    }

    void v(Map<String, JSONObject> map) {
        if (z.d(map)) {
            return;
        }
        this.b.putAll(map);
    }

    void w() {
        for (String str : this.b.keySet()) {
            if (str != null) {
                this.c.remove(str);
            }
        }
    }

    void x() {
        B("");
        C(true);
    }

    void y(Map<String, JSONObject> map) {
        if (z.d(map)) {
            return;
        }
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            String key = entry.getKey();
            JSONObject value = entry.getValue();
            if (!td.m.a(key) && !this.b.containsKey(key) && value != null) {
                try {
                    JSONObject jSONObject = new JSONObject(JSONObjectInstrumentation.toString(value));
                    Iterator<String> itKeys = value.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!k.contains(next)) {
                            jSONObject.remove(next);
                        }
                    }
                    this.c.put(key, jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    void z(Map<String, Object> map) {
        if (z.d(map)) {
            return;
        }
        String strQ = td.b.q(map, "target.clientCode", "");
        if (this.e != null && !strQ.equals(e())) {
            A(null);
        }
        this.e = map;
    }
}
