package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1446z2 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ U2 b;

    RunnableC1446z2(U2 u2, long j) {
        this.b = u2;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.F().k.b(this.a);
        this.b.a.b().q().b("Session timeout duration set", Long.valueOf(this.a));
    }
}
