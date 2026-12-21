package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W3 extends AbstractC3224x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f29823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final V3 f29824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final U3 f29825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final S3 f29826f;

    W3(W1 w10) {
        super(w10);
        this.f29824d = new V3(this);
        this.f29825e = new U3(this);
        this.f29826f = new S3(this);
    }

    static /* bridge */ /* synthetic */ void q(W3 w10, long j10) {
        w10.h();
        w10.s();
        w10.f30193a.b().v().b("Activity paused, time", Long.valueOf(j10));
        w10.f29826f.a(j10);
        if (w10.f30193a.z().D()) {
            w10.f29825e.b(j10);
        }
    }

    static /* bridge */ /* synthetic */ void r(W3 w10, long j10) {
        w10.h();
        w10.s();
        w10.f30193a.b().v().b("Activity resumed, time", Long.valueOf(j10));
        if (w10.f30193a.z().D() || w10.f30193a.F().f29592q.b()) {
            w10.f29825e.c(j10);
        }
        w10.f29826f.b();
        V3 v10 = w10.f29824d;
        v10.f29782a.h();
        if (v10.f29782a.f30193a.o()) {
            v10.b(v10.f29782a.f30193a.c().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.f29823c == null) {
            this.f29823c = new com.google.android.gms.internal.measurement.W(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3224x1
    protected final boolean n() {
        return false;
    }
}
