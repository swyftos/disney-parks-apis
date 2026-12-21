package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3129e2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f29915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzgw f29916b;

    RunnableC3129e2(zzgw zzgwVar, y4 y4Var) {
        this.f29916b = zzgwVar;
        this.f29915a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29916b.f30428f.e();
        this.f29916b.f30428f.v(this.f29915a);
    }
}
