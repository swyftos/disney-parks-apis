package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3221w3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f30364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f30365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C3120d f30366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C3120d f30367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G3 f30368e;

    RunnableC3221w3(G3 g10, boolean z10, y4 y4Var, boolean z11, C3120d c3120d, C3120d c3120d2) {
        this.f30368e = g10;
        this.f30364a = y4Var;
        this.f30365b = z11;
        this.f30366c = c3120d;
        this.f30367d = c3120d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30368e;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        C2608m.l(this.f30364a);
        this.f30368e.r(zzekVar, this.f30365b ? null : this.f30366c, this.f30364a);
        this.f30368e.E();
    }
}
