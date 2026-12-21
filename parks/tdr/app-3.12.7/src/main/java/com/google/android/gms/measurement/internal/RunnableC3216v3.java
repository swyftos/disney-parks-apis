package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3216v3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f30348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f30349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C3212v f30350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f30351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G3 f30352e;

    RunnableC3216v3(G3 g10, boolean z10, y4 y4Var, boolean z11, C3212v c3212v, String str) {
        this.f30352e = g10;
        this.f30348a = y4Var;
        this.f30349b = z11;
        this.f30350c = c3212v;
        this.f30351d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30352e;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        C2608m.l(this.f30348a);
        this.f30352e.r(zzekVar, this.f30349b ? null : this.f30350c, this.f30348a);
        this.f30352e.E();
    }
}
