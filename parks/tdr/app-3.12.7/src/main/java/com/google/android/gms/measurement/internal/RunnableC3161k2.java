package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3161k2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p4 f30104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y4 f30105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzgw f30106c;

    RunnableC3161k2(zzgw zzgwVar, p4 p4Var, y4 y4Var) {
        this.f30106c = zzgwVar;
        this.f30104a = p4Var;
        this.f30105b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30106c.f30428f.e();
        if (this.f30104a.zza() == null) {
            this.f30106c.f30428f.u(this.f30104a, this.f30105b);
        } else {
            this.f30106c.f30428f.B(this.f30104a, this.f30105b);
        }
    }
}
