package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Y1 implements Runnable {
    final /* synthetic */ C1331d a;
    final /* synthetic */ y4 b;
    final /* synthetic */ zzgw c;

    Y1(zzgw zzgwVar, C1331d c1331d, y4 y4Var) {
        this.c = zzgwVar;
        this.a = c1331d;
        this.b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.f.e();
        if (this.a.c.zza() == null) {
            this.c.f.t(this.a, this.b);
        } else {
            this.c.f.z(this.a, this.b);
        }
    }
}
