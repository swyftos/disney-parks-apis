package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cn4 implements ik3, gc0 {
    public final ik3 a;
    public final mo2 b;
    public final jz4 c;
    public gc0 d;

    public cn4(ik3 ik3Var, mo2 mo2Var, jz4 jz4Var) {
        this.a = ik3Var;
        this.b = mo2Var;
        this.c = jz4Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        try {
            this.b.accept(gc0Var);
            if (d04.a(this.d, gc0Var)) {
                this.d = gc0Var;
                this.a.c(this);
            }
        } catch (Throwable th) {
            lc4.a(th);
            gc0Var.c();
            this.d = d04.DISPOSED;
            ik3 ik3Var = this.a;
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        gc0 gc0Var = this.d;
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var) {
            ud0.g(th);
        } else {
            this.d = d04Var;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        gc0 gc0Var = this.d;
        d04 d04Var = d04.DISPOSED;
        if (gc0Var != d04Var) {
            this.d = d04Var;
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        gc0 gc0Var = this.d;
        d04 d04Var = d04.DISPOSED;
        if (gc0Var != d04Var) {
            this.d = d04Var;
            try {
                this.c.run();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
            gc0Var.c();
        }
    }
}
