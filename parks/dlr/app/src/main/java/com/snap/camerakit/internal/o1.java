package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o1 extends AtomicBoolean implements ik3, gc0 {
    public final ik3 a;
    public final y22 b;
    public gc0 c;

    public o1(ik3 ik3Var, y22 y22Var) {
        this.a = ik3Var;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (get()) {
            return;
        }
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (get()) {
            ud0.g(th);
        } else {
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (compareAndSet(false, true)) {
            this.b.l(new v46(this));
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (get()) {
            return;
        }
        this.a.a();
    }
}
