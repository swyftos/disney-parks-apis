package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ux2 implements ik3, gc0 {
    public final ik3 a;
    public final mo2 b;
    public gc0 c;
    public boolean d;

    public ux2(ik3 ik3Var, mo2 mo2Var) {
        this.a = ik3Var;
        this.b = mo2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        try {
            this.b.accept(obj);
            this.a.a(obj);
        } catch (Throwable th) {
            lc4.a(th);
            this.c.c();
            a(th);
        }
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
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }
}
