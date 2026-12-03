package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W3 extends AbstractC1435x1 {
    private Handler c;
    protected final V3 d;
    protected final U3 e;
    protected final S3 f;

    W3(W1 w1) {
        super(w1);
        this.d = new V3(this);
        this.e = new U3(this);
        this.f = new S3(this);
    }

    static /* bridge */ /* synthetic */ void q(W3 w3, long j) {
        w3.h();
        w3.s();
        w3.a.b().v().b("Activity paused, time", Long.valueOf(j));
        w3.f.a(j);
        if (w3.a.z().D()) {
            w3.e.b(j);
        }
    }

    static /* bridge */ /* synthetic */ void r(W3 w3, long j) {
        w3.h();
        w3.s();
        w3.a.b().v().b("Activity resumed, time", Long.valueOf(j));
        if (w3.a.z().D() || w3.a.F().q.b()) {
            w3.e.c(j);
        }
        w3.f.b();
        V3 v3 = w3.d;
        v3.a.h();
        if (v3.a.a.o()) {
            v3.b(v3.a.a.c().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.c == null) {
            this.c = new com.google.android.gms.internal.measurement.W(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    protected final boolean n() {
        return false;
    }
}
