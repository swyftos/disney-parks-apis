package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Z1 implements Runnable {
    final /* synthetic */ C1331d a;
    final /* synthetic */ zzgw b;

    Z1(zzgw zzgwVar, C1331d c1331d) {
        this.b = zzgwVar;
        this.a = c1331d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.e();
        if (this.a.c.zza() == null) {
            this.b.f.s(this.a);
        } else {
            this.b.f.y(this.a);
        }
    }
}
