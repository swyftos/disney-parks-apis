package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.Z2;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC1088n f13949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f13950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1077c f13951c;

    C(C1077c c1077c, InterfaceC1088n interfaceC1088n, String str, boolean z4) {
        this.f13949a = interfaceC1088n;
        this.f13950b = str;
        Objects.requireNonNull(c1077c);
        this.f13951c = c1077c;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        C1077c c1077c = this.f13951c;
        if (!c1077c.F(30000L)) {
            Z2 z4 = Z2.c;
            C1081g c1081g = c0.f14070j;
            c1077c.f0(z4, 9, c1081g);
            this.f13949a.a(c1081g, com.google.android.gms.internal.play_billing.z.t());
            return null;
        }
        String str = this.f13950b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Please provide a valid product type.");
            Z2 z5 = Z2.r0;
            C1081g c1081g2 = c0.f14065e;
            c1077c.f0(z5, 9, c1081g2);
            this.f13949a.a(c1081g2, com.google.android.gms.internal.play_billing.z.t());
            return null;
        }
        n0 n0VarE0 = c1077c.e0(str, false, 9);
        if (n0VarE0.b() != null) {
            this.f13949a.a(n0VarE0.a(), n0VarE0.b());
            return null;
        }
        this.f13949a.a(n0VarE0.a(), com.google.android.gms.internal.play_billing.z.t());
        return null;
    }
}
