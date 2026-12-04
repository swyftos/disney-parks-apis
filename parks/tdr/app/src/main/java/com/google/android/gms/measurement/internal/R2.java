package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R2 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ U2 b;

    R2(U2 u2, boolean z) {
        this.b = u2;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.b.a.o();
        boolean zN = this.b.a.n();
        this.b.a.k(this.a);
        if (zN == this.a) {
            this.b.a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.a));
        }
        if (this.b.a.o() == zO || this.b.a.o() != this.b.a.n()) {
            this.b.a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.a), Boolean.valueOf(zO));
        }
        this.b.P();
    }
}
