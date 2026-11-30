package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wc4 extends AtomicReference implements gc0 {
    public final AtomicReference a;
    public final yn4 b;
    public final jz4 c;

    public wc4(nj1 nj1Var, yn4 yn4Var, jz4 jz4Var) {
        this.b = yn4Var;
        this.c = jz4Var;
        this.a = new AtomicReference(nj1Var);
    }

    public final void a(Throwable th) {
        Object obj = get();
        d04 d04Var = d04.DISPOSED;
        if (obj != d04Var) {
            lazySet(d04Var);
            if (this.b == null) {
                ud0.g(new nr0(th));
            } else {
                try {
                    vc0.j(th, "error");
                    throw th;
                } catch (Throwable th2) {
                    lc4.a(th2);
                    ud0.g(new xx2(Arrays.asList(th, th2)));
                }
            }
        } else {
            ud0.g(th);
        }
        nj1 nj1Var = (nj1) this.a.getAndSet(null);
        if (nj1Var != null) {
            nj1Var.b(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        nj1 nj1Var = (nj1) this.a.getAndSet(null);
        if (nj1Var != null) {
            nj1Var.b(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    public final void a() {
        Object obj = get();
        d04 d04Var = d04.DISPOSED;
        if (obj != d04Var) {
            lazySet(d04Var);
            try {
                this.c.run();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        }
        nj1 nj1Var = (nj1) this.a.getAndSet(null);
        if (nj1Var != null) {
            nj1Var.b(this);
        }
    }
}
