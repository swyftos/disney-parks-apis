package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1357h2 implements Runnable {
    final /* synthetic */ C1423v a;
    final /* synthetic */ y4 b;
    final /* synthetic */ zzgw c;

    RunnableC1357h2(zzgw zzgwVar, C1423v c1423v, y4 y4Var) {
        this.c = zzgwVar;
        this.a = c1423v;
        this.b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.s4(this.c.V(this.a, this.b), this.b);
    }
}
