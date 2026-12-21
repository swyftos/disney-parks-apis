package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class zzbg extends zzw {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f23713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f23714g;

    @Override // com.google.android.gms.internal.play_billing.zzx
    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f23713f;
            Z2 z10 = Z2.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL;
            C2497g c2497g = c0.f23546h;
            int i10 = Z.f23488a;
            a0Var.k(Z.b(z10, 15, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23714g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        C2497g c2497gA = c0.a(iB, com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient"));
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iB);
            a0 a0Var2 = this.f23713f;
            Z2 z11 = Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = Z.f23488a;
            a0Var2.k(Z.b(z11, 15, c2497gA, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23714g);
            throw null;
        }
        try {
            new C2491a(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS"));
            throw null;
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e10);
            a0 a0Var3 = this.f23713f;
            Z2 z12 = Z2.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS;
            C2497g c2497g2 = c0.f23546h;
            int i12 = Z.f23488a;
            a0Var3.k(Z.b(z12, 15, c2497g2, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23714g);
            throw null;
        }
    }
}
