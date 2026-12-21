package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S<V> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final W<V> f28873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceFutureC3057s0<? extends V> f28874b;

    S(W w10, InterfaceFutureC3057s0 interfaceFutureC3057s0) {
        this.f28873a = w10;
        this.f28874b = interfaceFutureC3057s0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f28873a.f29085a != this) {
            return;
        }
        if (AbstractC2978c0.j(this.f28873a, this, W.t(this.f28874b))) {
            W.w(this.f28873a, false);
        }
    }
}
