package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.O5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    protected long f29769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    protected long f29770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC3178o f29771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ W3 f29772d;

    public U3(W3 w10) {
        this.f29772d = w10;
        this.f29771c = new T3(this, w10.f30193a);
        long jC = w10.f30193a.c().c();
        this.f29769a = jC;
        this.f29770b = jC;
    }

    final void a() {
        this.f29771c.b();
        this.f29769a = 0L;
        this.f29770b = 0L;
    }

    final void b(long j10) {
        this.f29771c.b();
    }

    final void c(long j10) {
        this.f29772d.h();
        this.f29771c.b();
        this.f29769a = j10;
        this.f29770b = j10;
    }

    public final boolean d(boolean z10, boolean z11, long j10) {
        this.f29772d.h();
        this.f29772d.i();
        O5.b();
        if (!this.f29772d.f30193a.z().B(null, C3155j1.f30038f0) || this.f29772d.f30193a.o()) {
            this.f29772d.f30193a.F().f29590o.b(this.f29772d.f30193a.c().a());
        }
        long j11 = j10 - this.f29769a;
        if (!z10 && j11 < 1000) {
            this.f29772d.f30193a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j11));
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f29770b;
            this.f29770b = j10;
        }
        this.f29772d.f30193a.b().v().b("Recording user engagement, ms", Long.valueOf(j11));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        t4.y(this.f29772d.f30193a.K().t(!this.f29772d.f30193a.z().D()), bundle, true);
        if (!z11) {
            this.f29772d.f30193a.I().u("auto", "_e", bundle);
        }
        this.f29769a = j10;
        this.f29771c.b();
        this.f29771c.d(3600000L);
        return true;
    }
}
