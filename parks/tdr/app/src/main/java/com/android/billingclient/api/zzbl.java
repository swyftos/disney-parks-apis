package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.zzag;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class zzbl extends zzag {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f14245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f14246g;

    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f14245f;
            Z2 z4 = Z2.I0;
            C1081g c1081g = c0.f14068h;
            int i5 = Z.f14010a;
            a0Var.k(Z.b(z4, 14, c1081g, null, g3.b), this.f14246g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        C1081g c1081gA = c0.a(iB, com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient"));
        if (iB == 0) {
            throw null;
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iB);
        a0 a0Var2 = this.f14245f;
        Z2 z5 = Z2.x;
        int i6 = Z.f14010a;
        a0Var2.k(Z.b(z5, 14, c1081gA, null, g3.b), this.f14246g);
        throw null;
    }
}
