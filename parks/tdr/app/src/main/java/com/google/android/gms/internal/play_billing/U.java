package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U {
    static final U d = new U();
    final Runnable a;
    final Executor b;
    U c;

    U() {
        this.a = null;
        this.b = null;
    }

    U(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
