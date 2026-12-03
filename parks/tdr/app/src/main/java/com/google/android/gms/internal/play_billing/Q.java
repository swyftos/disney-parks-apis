package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q {
    static final Q c;
    static final Q d;
    final boolean a;
    final Throwable b;

    static {
        if (AbstractC1189c0.f) {
            d = null;
            c = null;
        } else {
            d = new Q(false, null);
            c = new Q(true, null);
        }
    }

    Q(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
