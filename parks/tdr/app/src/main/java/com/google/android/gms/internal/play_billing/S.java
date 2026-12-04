package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S<V> implements Runnable {
    final W<V> a;
    final InterfaceFutureC1268s0<? extends V> b;

    S(W w, InterfaceFutureC1268s0 interfaceFutureC1268s0) {
        this.a = w;
        this.b = interfaceFutureC1268s0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (AbstractC1189c0.j(this.a, this, W.t(this.b))) {
            W.w(this.a, false);
        }
    }
}
