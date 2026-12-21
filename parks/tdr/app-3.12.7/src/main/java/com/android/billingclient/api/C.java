package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractC3091z;
import com.google.android.gms.internal.play_billing.Z2;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC2504n f23427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f23428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C2493c f23429c;

    C(C2493c c2493c, InterfaceC2504n interfaceC2504n, String str, boolean z10) {
        this.f23427a = interfaceC2504n;
        this.f23428b = str;
        Objects.requireNonNull(c2493c);
        this.f23429c = c2493c;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        C2493c c2493c = this.f23429c;
        if (!c2493c.F(30000L)) {
            Z2 z10 = Z2.SERVICE_CONNECTION_NOT_READY;
            C2497g c2497g = c0.f23548j;
            c2493c.f0(z10, 9, c2497g);
            this.f23427a.a(c2497g, AbstractC3091z.t());
            return null;
        }
        String str = this.f23428b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Please provide a valid product type.");
            Z2 z11 = Z2.EMPTY_PRODUCT_TYPE;
            C2497g c2497g2 = c0.f23543e;
            c2493c.f0(z11, 9, c2497g2);
            this.f23427a.a(c2497g2, AbstractC3091z.t());
            return null;
        }
        n0 n0VarE0 = c2493c.e0(str, false, 9);
        if (n0VarE0.b() != null) {
            this.f23427a.a(n0VarE0.a(), n0VarE0.b());
            return null;
        }
        this.f23427a.a(n0VarE0.a(), AbstractC3091z.t());
        return null;
    }
}
