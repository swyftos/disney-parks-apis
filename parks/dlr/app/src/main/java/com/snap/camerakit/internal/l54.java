package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l54 implements ku3 {
    public final ku3 a;
    public final mx3 b;
    public boolean d = true;
    public final v21 c = new v21();

    public l54(ku3 ku3Var, mx3 mx3Var) {
        this.a = ku3Var;
        this.b = mx3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.d) {
            this.d = false;
        }
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        this.c.e(at0Var);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.d) {
            this.d = false;
            this.b.b(this);
        } else {
            this.a.a();
        }
    }
}
