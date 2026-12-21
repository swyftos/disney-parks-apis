package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.zzag;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class zzbl extends zzag {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f23723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f23724g;

    @Override // com.google.android.gms.internal.play_billing.zzah
    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f23723f;
            Z2 z10 = Z2.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL;
            C2497g c2497g = c0.f23546h;
            int i10 = Z.f23488a;
            a0Var.k(Z.b(z10, 14, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23724g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        C2497g c2497gA = c0.a(iB, com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient"));
        if (iB == 0) {
            throw null;
        }
        com.google.android.gms.internal.play_billing.G.l("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iB);
        a0 a0Var2 = this.f23723f;
        Z2 z11 = Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
        int i11 = Z.f23488a;
        a0Var2.k(Z.b(z11, 14, c2497gA, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23724g);
        throw null;
    }
}
