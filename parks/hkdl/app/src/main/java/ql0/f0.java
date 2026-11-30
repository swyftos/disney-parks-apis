package ql0;

import android.content.Context;
import android.text.TextUtils;
import kotlin.time.DurationKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class f0 extends c0 {
    private final Context l;
    c.d m;
    boolean n;

    f0(Context context, v vVar, boolean z) {
        super(context, vVar);
        this.l = context;
        this.n = !z;
    }

    private void P(JSONObject jSONObject) throws JSONException {
        String strA = w.d().a();
        long jB = w.d().b();
        long jE = w.d().e();
        int i = 2;
        if ("bnc_no_value".equals(this.e.l())) {
            if (jE - jB < DurationKt.MILLIS_IN_DAY) {
                i = 0;
            }
        } else if (this.e.l().equals(strA)) {
            i = 1;
        }
        jSONObject.put(t.Update.getKey(), i);
        jSONObject.put(t.FirstInstallTime.getKey(), jB);
        jSONObject.put(t.LastUpdateTime.getKey(), jE);
        long jI = this.e.I("bnc_original_install_time");
        if (jI == 0) {
            this.e.I0("bnc_original_install_time", jB);
        } else {
            jB = jI;
        }
        jSONObject.put(t.OriginalInstallTime.getKey(), jB);
        long jI2 = this.e.I("bnc_last_known_update_time");
        if (jI2 < jE) {
            this.e.I0("bnc_previous_update_time", jI2);
            this.e.I0("bnc_last_known_update_time", jE);
        }
        jSONObject.put(t.PreviousUpdateTime.getKey(), this.e.I("bnc_previous_update_time"));
    }

    @Override // ql0.c0
    protected void D(JSONObject jSONObject) throws JSONException {
        super.D(jSONObject);
        this.e.i0(jSONObject);
        String strA = w.d().a();
        if (!w.g(strA)) {
            jSONObject.put(t.AppVersion.getKey(), strA);
        }
        P(jSONObject);
        K(this.l, jSONObject);
        String str = c.I;
        if (TextUtils.isEmpty(str) || str.equals("bnc_no_value")) {
            return;
        }
        jSONObject.put(t.Identity.getKey(), str);
    }

    @Override // ql0.c0
    protected boolean E() {
        return true;
    }

    @Override // ql0.c0
    protected boolean G() {
        return true;
    }

    void O(j0 j0Var, c cVar) {
        tl0.a.g(cVar.o);
        cVar.G0();
        j.l("onInitSessionCompleted on thread " + Thread.currentThread().getName());
    }

    void Q() {
        j.l("updateLinkReferrerParams retrieved " + this.e.H());
        if (this.e.H() == null || TextUtils.isEmpty(this.e.H().trim())) {
            j.l("linkIdentifier is null or empty, resetting to bnc_no_value");
            this.e.H0("bnc_no_value");
            this.e.G0("bnc_no_value");
        }
        String strH = this.e.H();
        if (!strH.equals("bnc_no_value")) {
            try {
                k().put(t.LinkIdentifier.getKey(), strH);
            } catch (JSONException e) {
                j.m("Caught JSONException " + e.getMessage());
            }
        }
        String strW = this.e.w();
        if (!strW.equals("bnc_no_value")) {
            try {
                k().put(t.GoogleSearchInstallReferrer.getKey(), strW);
            } catch (JSONException e2) {
                j.m("Caught JSONException " + e2.getMessage());
            }
        }
        String strJ = this.e.j();
        if (!strJ.equals("bnc_no_value")) {
            try {
                k().put(t.GooglePlayInstallReferrer.getKey(), strJ);
            } catch (JSONException e3) {
                j.m("Caught JSONException " + e3.getMessage());
            }
        }
        String strK = this.e.k();
        if (!"bnc_no_value".equals(strK)) {
            try {
                if (strK.equals(t.Meta_Install_Referrer.getKey())) {
                    k().put(t.App_Store.getKey(), t.Google_Play_Store.getKey());
                    k().put(t.Is_Meta_Click_Through.getKey(), this.e.F());
                } else {
                    k().put(t.App_Store.getKey(), strK);
                }
            } catch (JSONException e4) {
                j.m("Caught JSONException " + e4.getMessage());
            }
        }
        if (this.e.g0()) {
            try {
                k().put(t.AndroidAppLinkURL.getKey(), this.e.i());
                k().put(t.IsFullAppConv.getKey(), true);
            } catch (JSONException e5) {
                j.m("Caught JSONException " + e5.getMessage());
            }
        }
    }

    @Override // ql0.c0
    public void u() {
        super.u();
        JSONObject jSONObjectK = k();
        try {
            String strI = this.e.i();
            if (!strI.equals("bnc_no_value")) {
                jSONObjectK.put(t.AndroidAppLinkURL.getKey(), strI);
            }
            String strL = this.e.L();
            if (!strL.equals("bnc_no_value")) {
                jSONObjectK.put(t.AndroidPushIdentifier.getKey(), strL);
            }
            String strV = this.e.v();
            if (!strV.equals("bnc_no_value")) {
                jSONObjectK.put(t.External_Intent_URI.getKey(), strV);
            }
            String strU = this.e.u();
            if (!strU.equals("bnc_no_value")) {
                jSONObjectK.put(t.External_Intent_Extra.getKey(), strU);
            }
            String strY = this.e.y();
            if (!TextUtils.isEmpty(strY) && !strY.equals("bnc_no_value")) {
                jSONObjectK.put(t.InitialReferrer.getKey(), strY);
            }
            String strB0 = this.e.b0();
            long jA0 = this.e.a0();
            if (!TextUtils.isEmpty(strB0) && !"bnc_no_value".equals(strB0)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(t.UX_Type.getKey(), strB0);
                jSONObject.put(t.URL_Load_MS.getKey(), jA0);
                jSONObjectK.put(t.Web_Link_Context.getKey(), jSONObject);
                this.e.U0(null);
                this.e.T0(0L);
            }
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
        c.y(false);
    }

    @Override // ql0.c0
    public void v(j0 j0Var, c cVar) {
        c.P().F0();
    }

    @Override // ql0.c0
    protected boolean x() {
        JSONObject jSONObjectK = k();
        if (!jSONObjectK.has(t.AndroidAppLinkURL.getKey()) && !jSONObjectK.has(t.AndroidPushIdentifier.getKey()) && !jSONObjectK.has(t.LinkIdentifier.getKey())) {
            return super.x();
        }
        jSONObjectK.remove(t.RandomizedDeviceToken.getKey());
        jSONObjectK.remove(t.RandomizedBundleToken.getKey());
        jSONObjectK.remove(t.External_Intent_Extra.getKey());
        jSONObjectK.remove(t.External_Intent_URI.getKey());
        jSONObjectK.remove(t.FirstInstallTime.getKey());
        jSONObjectK.remove(t.LastUpdateTime.getKey());
        jSONObjectK.remove(t.OriginalInstallTime.getKey());
        jSONObjectK.remove(t.PreviousUpdateTime.getKey());
        jSONObjectK.remove(t.InstallBeginTimeStamp.getKey());
        jSONObjectK.remove(t.ClickedReferrerTimeStamp.getKey());
        jSONObjectK.remove(t.HardwareID.getKey());
        jSONObjectK.remove(t.IsHardwareIDReal.getKey());
        jSONObjectK.remove(t.LocalIP.getKey());
        jSONObjectK.remove(t.ReferrerGclid.getKey());
        jSONObjectK.remove(t.Identity.getKey());
        jSONObjectK.remove(t.AnonID.getKey());
        try {
            jSONObjectK.put(t.TrackingDisabled.getKey(), true);
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
        return true;
    }
}
