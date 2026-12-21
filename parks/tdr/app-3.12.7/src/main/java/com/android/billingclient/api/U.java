package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.InterfaceC3023l0;
import com.google.android.gms.internal.play_billing.Z2;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class U implements InterfaceC3023l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p146l0.a f23478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f23479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ X f23480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f23481d;

    U(X x10, int i10, p146l0.a aVar, Runnable runnable) {
        this.f23481d = i10;
        this.f23478a = aVar;
        this.f23479b = runnable;
        Objects.requireNonNull(x10);
        this.f23480c = x10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3023l0
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        X x10 = this.f23480c;
        if (!X.H0(iIntValue)) {
            this.f23479b.run();
        } else {
            this.f23478a.accept(x10.I0(this.f23481d, num.intValue()));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3023l0
    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f23480c.K0(Z2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, c0.f23538F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f23480c.K0(Z2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, c0.f23538F);
            com.google.android.gms.internal.play_billing.G.m("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f23479b.run();
    }
}
