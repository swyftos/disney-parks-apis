package com.adobe.marketing.mobile.edge.identity;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.t;
import ed.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class o {
    private final v a;
    private final v b;

    o(ed.h hVar) {
        this.a = hVar.a("com.adobe.edge.identity");
        this.b = hVar.a("visitorIDServiceDataStore");
    }

    b a() {
        v vVar = this.b;
        if (vVar == null) {
            t.a("EdgeIdentity", "IdentityStorageManager", "Identity direct named collection is null. Unable to load ECID from Identity Direct persistence.", new Object[0]);
            return null;
        }
        String string = vVar.getString("ADOBEMOBILE_PERSISTED_MID", null);
        if (td.m.a(string)) {
            return null;
        }
        return new b(string);
    }

    m b() {
        v vVar = this.a;
        if (vVar == null) {
            t.f("EdgeIdentity", "IdentityStorageManager", "EdgeIdentity named collection is null. Unable to load saved identity properties from persistence.", new Object[0]);
            return null;
        }
        String string = vVar.getString("identity.properties", null);
        if (string == null) {
            t.a("EdgeIdentity", "IdentityStorageManager", "No previous properties were stored in persistence. Current identity properties are null", new Object[0]);
            return null;
        }
        try {
            return new m(td.g.e(new JSONObject(string)));
        } catch (JSONException unused) {
            t.a("EdgeIdentity", "IdentityStorageManager", "Serialization error while reading properties jsonString from persistence. Unable to load saved identity properties from persistence.", new Object[0]);
            return null;
        }
    }

    void c(m mVar) {
        if (this.a == null) {
            t.f("EdgeIdentity", "IdentityStorageManager", "EdgeIdentity named collection is null. Unable to write identity properties to persistence.", new Object[0]);
        } else if (mVar == null) {
            t.a("EdgeIdentity", "IdentityStorageManager", "Identity Properties are null, removing them from persistence.", new Object[0]);
            this.a.remove("identity.properties");
        } else {
            this.a.setString("identity.properties", JSONObjectInstrumentation.toString(new JSONObject(mVar.i())));
        }
    }
}
