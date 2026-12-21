package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3151i2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3212v f29976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzgw f29978c;

    RunnableC3151i2(zzgw zzgwVar, C3212v c3212v, String str) {
        this.f29978c = zzgwVar;
        this.f29976a = c3212v;
        this.f29977b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29978c.f30428f.e();
        this.f29978c.f30428f.k(this.f29976a, this.f29977b);
    }
}
