package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1384n implements Runnable {
    final /* synthetic */ InterfaceC1402q2 a;
    final /* synthetic */ AbstractC1389o b;

    RunnableC1384n(AbstractC1389o abstractC1389o, InterfaceC1402q2 interfaceC1402q2) {
        this.b = abstractC1389o;
        this.a = interfaceC1402q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d();
        if (C1325c.a()) {
            this.a.a().z(this);
            return;
        }
        boolean zE = this.b.e();
        this.b.c = 0L;
        if (zE) {
            this.b.c();
        }
    }
}
