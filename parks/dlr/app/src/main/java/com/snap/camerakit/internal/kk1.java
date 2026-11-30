package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk1 implements ku3, at0 {
    public final ku3 a;
    public final mo2 b;
    public final ig2 c;
    public final jz4 d;
    public at0 e;

    public kk1(ku3 ku3Var, mo2 mo2Var, ig2 ig2Var, jz4 jz4Var) {
        this.a = ku3Var;
        this.b = mo2Var;
        this.d = jz4Var;
        this.c = ig2Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        at0 at0Var = this.e;
        xc1 xc1Var = xc1.CANCELLED;
        if (at0Var != xc1Var) {
            this.e = xc1Var;
            try {
                this.d.run();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
            at0Var.b();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        try {
            this.b.accept(at0Var);
            if (xc1.a(this.e, at0Var)) {
                this.e = at0Var;
                this.a.d(this);
            }
        } catch (Throwable th) {
            lc4.a(th);
            at0Var.b();
            this.e = xc1.CANCELLED;
            ku3 ku3Var = this.a;
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.e != xc1.CANCELLED) {
            this.a.a(th);
        } else {
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.e != xc1.CANCELLED) {
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        try {
            this.c.getClass();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
        this.e.a(j);
    }
}
