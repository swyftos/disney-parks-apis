package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kt2 extends AtomicReference implements j73, gc0, mo2 {
    public final v75 a;
    public final jz4 b;

    public kt2(jz4 jz4Var, v75 v75Var) {
        this.a = v75Var;
        this.b = jz4Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        try {
            this.b.run();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
        lazySet(d04.DISPOSED);
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ud0.g(new nr0((Throwable) obj));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        try {
            this.a.accept(th);
        } catch (Throwable th2) {
            lc4.a(th2);
            ud0.g(th2);
        }
        lazySet(d04.DISPOSED);
    }
}
