package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r82 implements k41, gc0 {
    public final k41 a;
    public final pi2 b;
    public gc0 c;

    public r82(k41 k41Var, pi2 pi2Var) {
        this.a = k41Var;
        this.b = pi2Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        if (this.c == d04.DISPOSED) {
            ud0.g(th);
        } else {
            l(th);
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        gc0 gc0Var = this.c;
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var) {
            return;
        }
        try {
            this.b.b.accept(obj);
            this.c = d04Var;
            this.a.b(obj);
            k();
        } catch (Throwable th) {
            lc4.a(th);
            l(th);
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            try {
                this.b.getClass();
                this.c = gc0Var;
                this.a.c(this);
            } catch (Throwable th) {
                lc4.a(th);
                gc0Var.c();
                this.c = d04.DISPOSED;
                k41 k41Var = this.a;
                k41Var.c(m16.INSTANCE);
                k41Var.a(th);
            }
        }
    }

    public final void k() {
        try {
            this.b.getClass();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
    }

    public final void l(Throwable th) {
        try {
            this.b.getClass();
        } catch (Throwable th2) {
            lc4.a(th2);
            th = new xx2(Arrays.asList(th, th2));
        }
        this.c = d04.DISPOSED;
        this.a.a(th);
        k();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        gc0 gc0Var = this.c;
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var) {
            return;
        }
        try {
            this.b.getClass();
            this.c = d04Var;
            this.a.a();
            k();
        } catch (Throwable th) {
            lc4.a(th);
            l(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        try {
            this.b.getClass();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
        this.c.c();
        this.c = d04.DISPOSED;
    }
}
