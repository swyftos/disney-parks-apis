package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.O5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U3 {

    @VisibleForTesting
    protected long a;

    @VisibleForTesting
    protected long b;
    private final AbstractC1389o c;
    final /* synthetic */ W3 d;

    public U3(W3 w3) {
        this.d = w3;
        this.c = new T3(this, w3.a);
        long jC = w3.a.c().c();
        this.a = jC;
        this.b = jC;
    }

    final void a() {
        this.c.b();
        this.a = 0L;
        this.b = 0L;
    }

    final void b(long j) {
        this.c.b();
    }

    final void c(long j) {
        this.d.h();
        this.c.b();
        this.a = j;
        this.b = j;
    }

    public final boolean d(boolean z, boolean z2, long j) {
        this.d.h();
        this.d.i();
        O5.b();
        if (!this.d.a.z().B(null, C1366j1.f0) || this.d.a.o()) {
            this.d.a.F().o.b(this.d.a.c().a());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            this.d.a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        this.d.a.b().v().b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        t4.y(this.d.a.K().t(!this.d.a.z().D()), bundle, true);
        if (!z2) {
            this.d.a.I().u("auto", "_e", bundle);
        }
        this.a = j;
        this.c.b();
        this.c.d(3600000L);
        return true;
    }
}
