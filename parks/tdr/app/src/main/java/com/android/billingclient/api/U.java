package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.Z2;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class U implements com.google.android.gms.internal.play_billing.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p062m0.a f14000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f14001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ X f14002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f14003d;

    U(X x4, int i5, p062m0.a aVar, Runnable runnable) {
        this.f14003d = i5;
        this.f14000a = aVar;
        this.f14001b = runnable;
        Objects.requireNonNull(x4);
        this.f14002c = x4;
    }

    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        X x4 = this.f14002c;
        if (!X.H0(iIntValue)) {
            this.f14001b.run();
        } else {
            this.f14000a.accept(x4.I0(this.f14003d, num.intValue()));
        }
    }

    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f14002c.K0(Z2.r1, 28, c0.f14060F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f14002c.K0(Z2.k1, 28, c0.f14060F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f14001b.run();
    }
}
