package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U0 {
    static final U0 b;
    static final U0 c;
    final Throwable a;

    static {
        if (W3.d) {
            c = null;
            b = null;
        } else {
            c = new U0(false, null);
            b = new U0(true, null);
        }
    }

    U0(boolean z, Throwable th) {
        this.a = th;
    }
}
