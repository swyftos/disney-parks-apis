package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A4.d f29832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29833b;

    public X3(A4.d dVar) {
        C2608m.l(dVar);
        this.f29832a = dVar;
    }

    public final void a() {
        this.f29833b = 0L;
    }

    public final void b() {
        this.f29833b = this.f29832a.c();
    }

    public final boolean c(long j10) {
        return this.f29833b == 0 || this.f29832a.c() - this.f29833b >= 3600000;
    }
}
