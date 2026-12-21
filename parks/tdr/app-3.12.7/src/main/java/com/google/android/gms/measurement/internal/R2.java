package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f29717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U2 f29718b;

    R2(U2 u10, boolean z10) {
        this.f29718b = u10;
        this.f29717a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.f29718b.f30193a.o();
        boolean zN = this.f29718b.f30193a.n();
        this.f29718b.f30193a.k(this.f29717a);
        if (zN == this.f29717a) {
            this.f29718b.f30193a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.f29717a));
        }
        if (this.f29718b.f30193a.o() == zO || this.f29718b.f30193a.o() != this.f29718b.f30193a.n()) {
            this.f29718b.f30193a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.f29717a), Boolean.valueOf(zO));
        }
        this.f29718b.P();
    }
}
