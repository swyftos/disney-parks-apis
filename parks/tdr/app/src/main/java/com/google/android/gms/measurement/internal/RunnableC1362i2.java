package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1362i2 implements Runnable {
    final /* synthetic */ C1423v a;
    final /* synthetic */ String b;
    final /* synthetic */ zzgw c;

    RunnableC1362i2(zzgw zzgwVar, C1423v c1423v, String str) {
        this.c = zzgwVar;
        this.a = c1423v;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.f.e();
        this.c.f.k(this.a, this.b);
    }
}
