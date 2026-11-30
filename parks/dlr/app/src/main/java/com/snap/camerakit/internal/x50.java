package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x50 extends AtomicLong implements ku3, at0 {
    public final ku3 a;
    public final ae2 b;
    public final ov c = new ov(this);
    public final AtomicReference d = new AtomicReference();

    public x50(ku3 ku3Var, ae2 ae2Var) {
        this.a = ku3Var;
        this.b = ae2Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this.c);
        xc1.a(this.d);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        xc1.a(this.d, this, at0Var);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            xc1.a(this.d, this, j);
        }
    }
}
