package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jm2 extends AtomicReference implements ik3, gc0 {
    public final mo2 a;
    public final mo2 b;
    public final jz4 c;
    public final o62 d;

    public jm2(mo2 mo2Var, mo2 mo2Var2, jz4 jz4Var) {
        o62 o62Var = oi4.d;
        this.a = mo2Var;
        this.b = mo2Var2;
        this.c = jz4Var;
        this.d = o62Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (o()) {
            return;
        }
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            lc4.a(th);
            ((gc0) get()).c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            try {
                this.d.getClass();
            } catch (Throwable th) {
                lc4.a(th);
                gc0Var.c();
                a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (!o()) {
            lazySet(d04.DISPOSED);
            try {
                this.b.accept(th);
                return;
            } catch (Throwable th2) {
                lc4.a(th2);
                ud0.g(new xx2(Arrays.asList(th, th2)));
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (o()) {
            return;
        }
        lazySet(d04.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
    }
}
