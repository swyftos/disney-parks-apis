package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.C2991e3;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.K3;
import com.google.android.gms.internal.play_billing.O3;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.W2;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f23490a = 0;

    static {
        com.google.android.gms.internal.play_billing.C.c("com.android.vending.billing.PURCHASES_UPDATED", EnumC3001g3.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", EnumC3001g3.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", EnumC3001g3.ALTERNATIVE_BILLING_ACTION);
    }

    void a(R2 r10, int i10, long j10, boolean z10);

    void b(R2 r10);

    void c(R2 r10, long j10, boolean z10);

    void d(R2 r10, int i10, long j10);

    void e(C2991e3 c2991e3);

    void f(W2 w10, int i10);

    void g(K3 k10);

    void h(W2 w10, long j10, boolean z10);

    void i(W2 w10);

    void j(O3 o10);

    void k(R2 r10, int i10);
}
