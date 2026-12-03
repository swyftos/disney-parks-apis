package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O2 implements Runnable {
    final /* synthetic */ Boolean a;
    final /* synthetic */ U2 b;

    O2(U2 u2, Boolean bool) {
        this.b = u2;
        this.a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.O(this.a, true);
    }
}
