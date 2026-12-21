package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3173n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC3191q2 f30173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC3178o f30174b;

    RunnableC3173n(AbstractC3178o abstractC3178o, InterfaceC3191q2 interfaceC3191q2) {
        this.f30174b = abstractC3178o;
        this.f30173a = interfaceC3191q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30173a.d();
        if (C3114c.a()) {
            this.f30173a.a().z(this);
            return;
        }
        boolean zE = this.f30174b.e();
        this.f30174b.f30191c = 0L;
        if (zE) {
            this.f30174b.c();
        }
    }
}
