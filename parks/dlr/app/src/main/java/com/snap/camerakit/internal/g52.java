package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g52 implements ku3, at0 {
    public final ku3 a;
    public final al1 b;
    public at0 c;

    public g52(ku3 ku3Var, al1 al1Var) {
        this.a = ku3Var;
        this.b = al1Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        t83 t83Var;
        this.c.b();
        al1 al1Var = this.b;
        if (al1Var.i) {
            return;
        }
        xc1.a(al1Var.f);
        if (al1Var.b.getAndIncrement() != 0 || (t83Var = al1Var.g) == null) {
            return;
        }
        t83Var.clear();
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
        t83 t83Var;
        this.a.a(th);
        al1 al1Var = this.b;
        if (al1Var.i) {
            return;
        }
        xc1.a(al1Var.f);
        if (al1Var.b.getAndIncrement() != 0 || (t83Var = al1Var.g) == null) {
            return;
        }
        t83Var.clear();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        t83 t83Var;
        this.a.a();
        al1 al1Var = this.b;
        if (al1Var.i) {
            return;
        }
        xc1.a(al1Var.f);
        if (al1Var.b.getAndIncrement() != 0 || (t83Var = al1Var.g) == null) {
            return;
        }
        t83Var.clear();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.c.a(j);
    }
}
