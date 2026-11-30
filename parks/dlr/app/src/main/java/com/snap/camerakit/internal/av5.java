package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class av5 extends AtomicReference implements p1, gc0, Runnable {
    public final p1 a;
    public final y22 b;
    public Object c;
    public Throwable d;

    public av5(p1 p1Var, y22 y22Var) {
        this.a = p1Var;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.d = th;
        d04.a((AtomicReference) this, this.b.l(this));
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.c = obj;
        d04.a((AtomicReference) this, this.b.l(this));
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.d;
        if (th != null) {
            this.a.a(th);
        } else {
            this.a.b(this.c);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
