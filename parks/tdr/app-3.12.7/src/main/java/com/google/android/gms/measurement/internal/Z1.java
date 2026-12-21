package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3120d f29842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzgw f29843b;

    Z1(zzgw zzgwVar, C3120d c3120d) {
        this.f29843b = zzgwVar;
        this.f29842a = c3120d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29843b.f30428f.e();
        if (this.f29842a.f29894c.zza() == null) {
            this.f29843b.f30428f.s(this.f29842a);
        } else {
            this.f29843b.f30428f.y(this.f29842a);
        }
    }
}
