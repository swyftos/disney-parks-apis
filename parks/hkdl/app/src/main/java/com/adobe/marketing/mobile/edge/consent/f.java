package com.adobe.marketing.mobile.edge.consent;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.t;
import ed.v;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class f {
    private final v a;
    private g b;
    g c;

    f(v vVar) {
        this.a = vVar;
        g gVarB = b();
        this.b = gVarB;
        if (gVarB == null) {
            this.b = new g(new HashMap());
        }
    }

    private g b() {
        v vVar = this.a;
        if (vVar == null) {
            t.f("Consent", "ConsentManager", "loadConsentsFromPersistence failed due to unexpected null namedCollection.", new Object[0]);
            return null;
        }
        String string = vVar.getString("consent:preferences", null);
        if (string == null) {
            t.e("Consent", "ConsentManager", "No previous consents were stored in persistence. Current consent is null.", new Object[0]);
            return null;
        }
        try {
            return new g(td.g.e(new JSONObject(string)));
        } catch (JSONException unused) {
            t.a("Consent", "ConsentManager", "Serialization error while reading consent jsonString from persistence. Unable to load saved consents from persistence.", new Object[0]);
            return null;
        }
    }

    private void d(g gVar) {
        if (this.a == null) {
            t.f("Consent", "ConsentManager", "saveConsentsToPersistence failed due to unexpected null namedCollection.", new Object[0]);
        } else if (gVar.e()) {
            this.a.remove("consent:preferences");
        } else {
            this.a.setString("consent:preferences", JSONObjectInstrumentation.toString(new JSONObject(gVar.a())));
        }
    }

    g a() {
        g gVar = this.c;
        if (gVar == null || gVar.e()) {
            return new g(this.b);
        }
        g gVar2 = new g(this.c);
        gVar2.f(this.b);
        return gVar2;
    }

    boolean c(g gVar) {
        g gVarA = a();
        this.b.f(gVar);
        d(this.b);
        return !gVarA.c(a());
    }

    boolean e(g gVar) {
        g gVarA = a();
        this.c = gVar;
        return !gVarA.equals(a());
    }
}
