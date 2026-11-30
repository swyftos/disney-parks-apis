package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kf4 implements j73, gc0 {
    public final j73 a;
    public gc0 b;
    public final /* synthetic */ lp4 c;

    public kf4(lp4 lp4Var, j73 j73Var) {
        this.c = lp4Var;
        this.a = j73Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        if (this.b == d04.DISPOSED) {
            ud0.g(th);
            return;
        }
        try {
            this.c.c.accept(th);
            this.c.getClass();
        } catch (Throwable th2) {
            lc4.a(th2);
            th = new xx2(Arrays.asList(th, th2));
        }
        this.a.a(th);
        try {
            this.c.getClass();
        } catch (Throwable th3) {
            lc4.a(th3);
            ud0.g(th3);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        try {
            this.c.b.accept(gc0Var);
            if (d04.a(this.b, gc0Var)) {
                this.b = gc0Var;
                this.a.c(this);
            }
        } catch (Throwable th) {
            lc4.a(th);
            gc0Var.c();
            this.b = d04.DISPOSED;
            j73 j73Var = this.a;
            j73Var.c(m16.INSTANCE);
            j73Var.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        try {
            this.c.e.run();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        if (this.b == d04.DISPOSED) {
            return;
        }
        try {
            this.c.d.run();
            this.c.getClass();
            this.a.a();
            try {
                this.c.getClass();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.a.a(th2);
        }
    }
}
