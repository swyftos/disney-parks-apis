package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X3 {
    private final B4.e a;
    private long b;

    public X3(B4.e eVar) {
        C0819m.l(eVar);
        this.a = eVar;
    }

    public final void a() {
        this.b = 0L;
    }

    public final void b() {
        this.b = this.a.c();
    }

    public final boolean c(long j) {
        return this.b == 0 || this.a.c() - this.b >= 3600000;
    }
}
