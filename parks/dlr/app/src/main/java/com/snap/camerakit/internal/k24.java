package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k24 extends AtomicReference implements gc0 {
    public final AtomicReference a;
    public final mv3 b;
    public final jw1 c;

    public k24(og1 og1Var) {
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        this.b = mv3Var;
        this.c = jw1Var;
        this.a = new AtomicReference(og1Var);
    }

    public final void a(Throwable th) {
        Object obj = get();
        d04 d04Var = d04.DISPOSED;
        if (obj != d04Var) {
            lazySet(d04Var);
            try {
                this.b.getClass();
                ud0.g(new nr0(th));
            } catch (Throwable th2) {
                lc4.a(th2);
                ud0.g(new xx2(Arrays.asList(th, th2)));
            }
        } else {
            ud0.g(th);
        }
        og1 og1Var = (og1) this.a.getAndSet(null);
        if (og1Var != null) {
            og1Var.b(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        og1 og1Var = (og1) this.a.getAndSet(null);
        if (og1Var != null) {
            og1Var.b(this);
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
                this.c.getClass();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        }
        og1 og1Var = (og1) this.a.getAndSet(null);
        if (og1Var != null) {
            og1Var.b(this);
        }
    }
}
