package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.E3;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g4.h f14121b;

    g0(Context context) {
        try {
            i4.t.f(context);
            this.f14121b = i4.t.c().g(com.google.android.datatransport.cct.a.f16648g).a("PLAY_BILLING_LIBRARY", E3.class, g4.c.b("proto"), new g4.g() { // from class: com.android.billingclient.api.f0
                @Override // g4.g
                public final Object apply(Object obj) {
                    return ((E3) obj).a();
                }
            });
        } catch (Throwable unused) {
            this.f14120a = true;
        }
    }

    public final void a(E3 e5) {
        if (this.f14120a) {
            com.google.android.gms.internal.play_billing.G.l("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f14121b.a(g4.d.e(e5));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.G.l("BillingLogger", "logging failed.");
        }
    }
}
