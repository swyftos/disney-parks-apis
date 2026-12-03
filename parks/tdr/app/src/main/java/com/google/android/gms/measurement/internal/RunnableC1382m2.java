package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1382m2 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ zzgw b;

    RunnableC1382m2(zzgw zzgwVar, y4 y4Var) {
        this.b = zzgwVar;
        this.a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.e();
        this.b.f.q(this.a);
    }
}
