package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3157j3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f30082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f30083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ p4 f30084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ G3 f30085d;

    RunnableC3157j3(G3 g10, y4 y4Var, boolean z10, p4 p4Var) {
        this.f30085d = g10;
        this.f30082a = y4Var;
        this.f30083b = z10;
        this.f30084c = p4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30085d;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        C2608m.l(this.f30082a);
        this.f30085d.r(zzekVar, this.f30083b ? null : this.f30084c, this.f30082a);
        this.f30085d.E();
    }
}
