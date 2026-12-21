package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3146h2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3212v f29951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y4 f29952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzgw f29953c;

    RunnableC3146h2(zzgw zzgwVar, C3212v c3212v, y4 y4Var) {
        this.f29953c = zzgwVar;
        this.f29951a = c3212v;
        this.f29952b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29953c.s4(this.f29953c.V(this.f29951a, this.f29952b), this.f29952b);
    }
}
