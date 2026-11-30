package hl0;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class i0 extends f0 {
    i0(Context context, c.d dVar, boolean z) {
        super(context, v.RegisterOpen, z);
        this.m = dVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(t.RandomizedDeviceToken.getKey(), this.e.N());
            jSONObject.put(t.RandomizedBundleToken.getKey(), this.e.M());
            D(jSONObject);
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
            this.i = true;
        }
    }

    @Override // hl0.c0
    public boolean F() {
        return false;
    }

    @Override // hl0.c0
    public void e() {
        j.l(this + " clearCallbacks " + this.m);
        this.m = null;
    }

    @Override // hl0.c0
    public void p(int i, String str) {
        if (this.m == null || c.P().c0()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
        this.m.a(jSONObject, new g("Trouble initializing Branch. " + this + " failed. " + str, i));
    }

    @Override // hl0.c0
    public boolean r() {
        return false;
    }

    @Override // hl0.f0, hl0.c0
    public void u() {
        super.u();
        if (c.P().d0()) {
            c.d dVar = this.m;
            if (dVar != null) {
                dVar.a(c.P().Q(), null);
            }
            c.P().i.b(t.InstantDeepLinkSession.getKey(), "true");
            c.P().A0(false);
        }
    }

    @Override // hl0.f0, hl0.c0
    public void v(j0 j0Var, c cVar) {
        super.v(j0Var, cVar);
        j.l("onRequestSucceeded " + this + Constants.SINGLE_SPACE + j0Var + " on callback " + this.m);
        try {
            JSONObject jSONObjectC = j0Var.c();
            t tVar = t.LinkClickID;
            if (jSONObjectC.has(tVar.getKey())) {
                this.e.G0(j0Var.c().getString(tVar.getKey()));
            } else {
                this.e.G0("bnc_no_value");
            }
            JSONObject jSONObjectC2 = j0Var.c();
            t tVar2 = t.Invoke_Features;
            if (jSONObjectC2.has(tVar2.getKey()) && j0Var.c().getJSONObject(tVar2.getKey()).has("enhanced_web_link_ux")) {
                JSONObject jSONObject = j0Var.c().getJSONObject(tVar2.getKey());
                j.l("Opening browser from open request.");
                cVar.n0(jSONObject);
            } else {
                JSONObject jSONObjectC3 = j0Var.c();
                t tVar3 = t.Data;
                if (jSONObjectC3.has(tVar3.getKey())) {
                    this.e.Q0(j0Var.c().getString(tVar3.getKey()));
                } else {
                    this.e.Q0("bnc_no_value");
                }
                if (this.m != null && !c.P().c0()) {
                    this.m.a(cVar.Q(), null);
                }
            }
            this.e.q0(w.d().a());
        } catch (Exception e) {
            j.m("Caught Exception ServerRequestRegisterOpen onRequestSucceeded: " + e.getMessage());
        }
        O(j0Var, cVar);
    }
}
