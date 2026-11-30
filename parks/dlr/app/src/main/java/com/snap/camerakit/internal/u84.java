package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u84 extends AtomicReference implements k41, gc0 {
    public final k41 a;
    public final cu b;

    public u84(k41 k41Var, cu cuVar) {
        this.a = k41Var;
        this.b = cuVar;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        gc0 gc0Var = (gc0) get();
        if (gc0Var == d04.DISPOSED || !a0.d1.a(this, gc0Var, (Object) null)) {
            return;
        }
        this.b.i(new zx3(this.a, this));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
