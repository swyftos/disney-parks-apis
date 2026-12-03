package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.b3;
import com.google.android.gms.internal.play_billing.g3;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final /* synthetic */ class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14010a = 0;

    static {
        int i5 = a0.f14012a;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + com.google.android.gms.internal.play_billing.p.b(exc.getMessage());
            int i5 = com.google.android.gms.internal.play_billing.G.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static R2 b(Z2 z4, int i5, C1081g c1081g, String str, g3 g3Var) {
        try {
            X2 x2J = b3.J();
            x2J.u(c1081g.c());
            x2J.r(c1081g.a());
            if (c1081g.b() != 0) {
                x2J.s(c1081g.b());
            }
            if (z4 != null) {
                x2J.t(z4);
            }
            if (str != null) {
                x2J.q(str);
            }
            P2 p2L = R2.L();
            p2L.r(x2J);
            p2L.u(i5);
            if (!g3Var.equals(g3.b)) {
                p2L.q(g3Var);
            }
            return p2L.m();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static W2 c(int i5, g3 g3Var) {
        try {
            T2 t2J = W2.J();
            t2J.t(i5);
            if (!g3Var.equals(g3.b)) {
                t2J.q(g3Var);
            }
            return t2J.m();
        } catch (Exception e5) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to create logging payload", e5);
            return null;
        }
    }
}
