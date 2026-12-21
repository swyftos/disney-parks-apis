package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.C2976b3;
import com.google.android.gms.internal.play_billing.C3042p;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import com.google.android.gms.internal.play_billing.Z2;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final /* synthetic */ class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f23488a = 0;

    static {
        int i10 = a0.f23490a;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + C3042p.b(exc.getMessage());
            int i10 = com.google.android.gms.internal.play_billing.G.f28781a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static R2 b(Z2 z10, int i10, C2497g c2497g, String str, EnumC3001g3 enumC3001g3) {
        try {
            X2 x2J = C2976b3.J();
            x2J.u(c2497g.c());
            x2J.r(c2497g.a());
            if (c2497g.b() != 0) {
                x2J.s(c2497g.b());
            }
            if (z10 != null) {
                x2J.t(z10);
            }
            if (str != null) {
                x2J.q(str);
            }
            P2 p2L = R2.L();
            p2L.r(x2J);
            p2L.u(i10);
            if (!enumC3001g3.equals(EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED)) {
                p2L.q(enumC3001g3);
            }
            return (R2) p2L.m();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static W2 c(int i10, EnumC3001g3 enumC3001g3) {
        try {
            T2 t2J = W2.J();
            t2J.t(i10);
            if (!enumC3001g3.equals(EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED)) {
                t2J.q(enumC3001g3);
            }
            return (W2) t2J.m();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
