package ql0;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class h0 extends f0 {
    h0(Context context, c.d dVar, boolean z) {
        super(context, v.RegisterInstall, z);
        this.m = dVar;
        try {
            D(new JSONObject());
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
            this.i = true;
        }
    }

    @Override // ql0.c0
    public boolean F() {
        return false;
    }

    @Override // ql0.c0
    public void e() {
        j.l(this + " clearCallbacks");
        this.m = null;
    }

    @Override // ql0.c0
    public void p(int i, String str) {
        if (this.m != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
            } catch (JSONException e) {
                j.m("Caught JSONException " + e.getMessage());
            }
            this.m.a(jSONObject, new g("Trouble initializing Branch. " + this + " failed. " + str, i));
        }
    }

    @Override // ql0.c0
    public boolean r() {
        return false;
    }

    @Override // ql0.f0, ql0.c0
    public void u() {
        super.u();
        long jI = this.e.I("bnc_referrer_click_ts");
        long jI2 = this.e.I("bnc_install_begin_ts");
        long jI3 = this.e.I("bnc_referrer_click_server_ts");
        long jI4 = this.e.I("bnc_install_begin_server_ts");
        if (jI > 0) {
            try {
                k().put(t.ClickedReferrerTimeStamp.getKey(), jI);
            } catch (JSONException e) {
                j.m("Caught JSONException " + e.getMessage());
                return;
            }
        }
        if (jI2 > 0) {
            k().put(t.InstallBeginTimeStamp.getKey(), jI2);
        }
        if (!a.a().equals("bnc_no_value")) {
            k().put(t.LinkClickID.getKey(), a.a());
        }
        if (jI3 > 0) {
            k().put(t.ClickedReferrerServerTimeStamp.getKey(), jI3);
        }
        if (jI4 > 0) {
            k().put(t.InstallBeginServerTimeStamp.getKey(), jI4);
        }
        if (c.P() != null) {
            k().put(t.OperationalMetrics.getKey(), c.P().J().g());
        }
    }

    @Override // ql0.f0, ql0.c0
    public void v(j0 j0Var, c cVar) {
        super.v(j0Var, cVar);
        try {
            this.e.S0(j0Var.c().getString(t.Link.getKey()));
            JSONObject jSONObjectC = j0Var.c();
            t tVar = t.Data;
            if (jSONObjectC.has(tVar.getKey())) {
                JSONObject jSONObject = new JSONObject(j0Var.c().getString(tVar.getKey()));
                t tVar2 = t.Clicked_Branch_Link;
                if (jSONObject.has(tVar2.getKey()) && jSONObject.getBoolean(tVar2.getKey()) && this.e.B().equals("bnc_no_value")) {
                    this.e.A0(j0Var.c().getString(tVar.getKey()));
                }
            }
            JSONObject jSONObjectC2 = j0Var.c();
            t tVar3 = t.LinkClickID;
            if (jSONObjectC2.has(tVar3.getKey())) {
                this.e.G0(j0Var.c().getString(tVar3.getKey()));
            } else {
                this.e.G0("bnc_no_value");
            }
            JSONObject jSONObjectC3 = j0Var.c();
            t tVar4 = t.Invoke_Features;
            if (jSONObjectC3.has(tVar4.getKey()) && j0Var.c().getJSONObject(tVar4.getKey()).has("enhanced_web_link_ux")) {
                JSONObject jSONObject2 = j0Var.c().getJSONObject(tVar4.getKey());
                j.l("Opening browser from install request.");
                cVar.n0(jSONObject2);
            } else {
                if (j0Var.c().has(tVar.getKey())) {
                    this.e.Q0(j0Var.c().getString(tVar.getKey()));
                } else {
                    this.e.Q0("bnc_no_value");
                }
                c.d dVar = this.m;
                if (dVar != null) {
                    dVar.a(cVar.Q(), null);
                }
            }
            this.e.q0(w.d().a());
        } catch (Exception e) {
            j.m("Caught Exception ServerRequestRegisterInstall onRequestSucceeded: " + e.getMessage());
        }
        O(j0Var, cVar);
    }
}
