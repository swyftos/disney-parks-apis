package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class zzbg extends zzw {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f14235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f14236g;

    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            a0 a0Var = this.f14235f;
            Z2 z4 = Z2.M0;
            C1081g c1081g = c0.f14068h;
            int i5 = Z.f14010a;
            a0Var.k(Z.b(z4, 15, c1081g, null, g3.b), this.f14236g);
            throw null;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        C1081g c1081gA = c0.a(iB, com.google.android.gms.internal.play_billing.G.h(bundle, "BillingClient"));
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iB);
            a0 a0Var2 = this.f14235f;
            Z2 z5 = Z2.x;
            int i6 = Z.f14010a;
            a0Var2.k(Z.b(z5, 15, c1081gA, null, g3.b), this.f14236g);
            throw null;
        }
        try {
            new C1075a(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS"));
            throw null;
        } catch (JSONException e5) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e5);
            a0 a0Var3 = this.f14235f;
            Z2 z6 = Z2.N0;
            C1081g c1081g2 = c0.f14068h;
            int i7 = Z.f14010a;
            a0Var3.k(Z.b(z6, 15, c1081g2, null, g3.b), this.f14236g);
            throw null;
        }
    }
}
