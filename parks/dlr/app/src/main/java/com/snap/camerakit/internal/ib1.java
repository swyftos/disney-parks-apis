package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ib1 implements ku3, at0 {
    public final ku3 a;
    public final qs1 b;
    public at0 c;
    public boolean d;

    public ib1(ku3 ku3Var, qs1 qs1Var) {
        this.a = ku3Var;
        this.b = qs1Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        try {
            if (this.b.b(obj)) {
                this.a.a(obj);
                return;
            }
            this.d = true;
            this.c.b();
            this.a.a();
        } catch (Throwable th) {
            lc4.a(th);
            this.c.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.c.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            this.c = at0Var;
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.c.a(j);
    }
}
