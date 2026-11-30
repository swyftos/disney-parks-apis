package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rk5 extends AtomicReference implements p1, gc0 {
    public final p1 a;
    public gc0 b;

    public rk5(p1 p1Var, jz4 jz4Var) {
        this.a = p1Var;
        lazySet(jz4Var);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        jz4 jz4Var = (jz4) getAndSet(null);
        if (jz4Var != null) {
            try {
                jz4Var.run();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
            this.b.c();
        }
    }
}
