package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.zzac;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class zzbj extends zzac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f23719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f23720g;

    @Override // com.google.android.gms.internal.play_billing.zzad
    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f23719f;
            Z2 z10 = Z2.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            C2497g c2497g = c0.f23546h;
            int i10 = Z.f23488a;
            a0Var.k(Z.b(z10, 13, c2497g, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23720g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        String strH = com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient");
        C2497g.a aVarD = C2497g.d();
        aVarD.d(iB);
        aVarD.b(strH);
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "getBillingConfig() failed. Response code: " + iB);
            C2497g c2497gA = aVarD.a();
            a0 a0Var2 = this.f23719f;
            Z2 z11 = Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = Z.f23488a;
            a0Var2.k(Z.b(z11, 13, c2497gA, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23720g);
            throw null;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            aVarD.d(6);
            C2497g c2497gA2 = aVarD.a();
            a0 a0Var3 = this.f23719f;
            Z2 z12 = Z2.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i12 = Z.f23488a;
            a0Var3.k(Z.b(z12, 13, c2497gA2, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23720g);
            throw null;
        }
        try {
            new C2495e(bundle.getString("BILLING_CONFIG"));
            aVarD.a();
            throw null;
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
            a0 a0Var4 = this.f23719f;
            Z2 z13 = Z2.ERROR_DECODING_BILLING_CONFIG_DATA;
            C2497g c2497g2 = c0.f23546h;
            int i13 = Z.f23488a;
            a0Var4.k(Z.b(z13, 13, c2497g2, null, EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED), this.f23720g);
            throw null;
        }
    }
}
