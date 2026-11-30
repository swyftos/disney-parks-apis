package ql0;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class n0 {
    private boolean a = true;

    n0(Context context) {
        f(context);
    }

    public static /* synthetic */ void a(c.h hVar, JSONObject jSONObject, g gVar) {
        if (hVar != null) {
            hVar.a(false, jSONObject, gVar);
        }
    }

    private void d(Context context) {
        c.P().q();
        y yVarD = y.D(context);
        yVarD.P0("bnc_no_value");
        yVarD.G0("bnc_no_value");
        yVarD.H0("bnc_no_value");
        yVarD.n0("bnc_no_value");
        yVarD.B0("bnc_no_value");
        yVarD.o0("bnc_no_value");
        yVarD.p0("bnc_no_value");
        yVarD.y0("bnc_no_value");
        yVarD.z0("bnc_no_value");
        yVarD.x0("bnc_no_value");
        yVarD.w0("bnc_no_value");
        yVarD.Q0("bnc_no_value");
        yVarD.m0("bnc_no_value");
        yVarD.N0(new JSONObject());
        c.P().p();
    }

    private void e(c.d dVar) {
        j.l("onTrackingEnabled callback: " + dVar);
        c cVarP = c.P();
        if (cVarP != null) {
            cVarP.q0(cVarP.O(dVar, true), false);
        }
    }

    void b(Context context, boolean z, final c.h hVar) {
        j.l("disableTracking context: " + context + " disableTracking: " + z + " callback: " + hVar);
        if (this.a == z) {
            if (hVar != null) {
                j.l("Tracking state is already set to " + z + ". Returning the same to the callback");
                hVar.a(this.a, c.P().M(), null);
                return;
            }
            return;
        }
        this.a = z;
        y.D(context).r0("bnc_tracking_state", Boolean.valueOf(z));
        if (!z) {
            j.l("Tracking enabled. Registering app init");
            e(new c.d(hVar) { // from class: ql0.m0
                @Override // ql0.c.d
                public final void a(JSONObject jSONObject, g gVar) {
                    n0.a(null, jSONObject, gVar);
                }
            });
            return;
        }
        j.l("Tracking disabled. Clearing all pending requests");
        d(context);
        if (hVar != null) {
            hVar.a(true, null, null);
        }
    }

    boolean c() {
        return this.a;
    }

    void f(Context context) {
        this.a = y.D(context).m("bnc_tracking_state");
    }
}
