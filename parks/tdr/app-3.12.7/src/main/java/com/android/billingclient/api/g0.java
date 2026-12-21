package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.E3;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p071f4.h f23599b;

    g0(Context context) {
        try {
            p097h4.t.f(context);
            this.f23599b = p097h4.t.c().g(com.google.android.datatransport.cct.a.f26126g).a("PLAY_BILLING_LIBRARY", E3.class, p071f4.c.b("proto"), new p071f4.g() { // from class: com.android.billingclient.api.f0
                @Override // p071f4.g
                public final Object apply(Object obj) {
                    return ((E3) obj).a();
                }
            });
        } catch (Throwable unused) {
            this.f23598a = true;
        }
    }

    public final void a(E3 e10) {
        if (this.f23598a) {
            com.google.android.gms.internal.play_billing.G.l("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f23599b.b(p071f4.d.e(e10));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.G.l("BillingLogger", "logging failed.");
        }
    }
}
