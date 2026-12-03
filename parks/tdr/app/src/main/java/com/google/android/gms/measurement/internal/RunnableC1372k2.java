package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1372k2 implements Runnable {
    final /* synthetic */ p4 a;
    final /* synthetic */ y4 b;
    final /* synthetic */ zzgw c;

    RunnableC1372k2(zzgw zzgwVar, p4 p4Var, y4 y4Var) {
        this.c = zzgwVar;
        this.a = p4Var;
        this.b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.f.e();
        if (this.a.zza() == null) {
            this.c.f.u(this.a, this.b);
        } else {
            this.c.f.B(this.a, this.b);
        }
    }
}
