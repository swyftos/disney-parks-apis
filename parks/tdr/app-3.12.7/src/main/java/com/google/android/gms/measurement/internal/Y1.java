package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Y1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3120d f29836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y4 f29837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzgw f29838c;

    Y1(zzgw zzgwVar, C3120d c3120d, y4 y4Var) {
        this.f29838c = zzgwVar;
        this.f29836a = c3120d;
        this.f29837b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29838c.f30428f.e();
        if (this.f29836a.f29894c.zza() == null) {
            this.f29838c.f30428f.t(this.f29836a, this.f29837b);
        } else {
            this.f29838c.f30428f.z(this.f29836a, this.f29837b);
        }
    }
}
