package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.zzac;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class zzbj extends zzac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f14241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f14242g;

    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f14241f;
            Z2 z4 = Z2.E0;
            C1081g c1081g = c0.f14068h;
            int i5 = Z.f14010a;
            a0Var.k(Z.b(z4, 13, c1081g, null, g3.b), this.f14242g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        String strH = com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient");
        C1081g.a aVarD = C1081g.d();
        aVarD.d(iB);
        aVarD.b(strH);
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "getBillingConfig() failed. Response code: " + iB);
            C1081g c1081gA = aVarD.a();
            a0 a0Var2 = this.f14241f;
            Z2 z5 = Z2.x;
            int i6 = Z.f14010a;
            a0Var2.k(Z.b(z5, 13, c1081gA, null, g3.b), this.f14242g);
            throw null;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            aVarD.d(6);
            C1081g c1081gA2 = aVarD.a();
            a0 a0Var3 = this.f14241f;
            Z2 z6 = Z2.F0;
            int i7 = Z.f14010a;
            a0Var3.k(Z.b(z6, 13, c1081gA2, null, g3.b), this.f14242g);
            throw null;
        }
        try {
            new C1079e(bundle.getString("BILLING_CONFIG"));
            aVarD.a();
            throw null;
        } catch (JSONException e5) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e5);
            a0 a0Var4 = this.f14241f;
            Z2 z7 = Z2.G0;
            C1081g c1081g2 = c0.f14068h;
            int i8 = Z.f14010a;
            a0Var4.k(Z.b(z7, 13, c1081g2, null, g3.b), this.f14242g);
            throw null;
        }
    }
}
