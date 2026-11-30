package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wj4 extends si {
    public final tm3 a;
    public final t30 b;
    public final /* synthetic */ wn1 c;

    public wj4(wn1 wn1Var, tm3 tm3Var, q11 q11Var) {
        this.c = wn1Var;
        this.a = tm3Var;
        this.b = (t30) gt0.a(q11Var, "resolver");
    }

    @Override // com.snap.camerakit.internal.si
    public final void a(et etVar) {
        hj4 hj4Var = this.c.o;
        hj4Var.b.add((Runnable) gt0.a(new p74(this, etVar), "runnable is null"));
        hj4Var.a();
    }

    @Override // com.snap.camerakit.internal.si
    public final void b(lg2 lg2Var) {
        if (lg2Var.f()) {
            throw new IllegalArgumentException("the error status must not be OK");
        }
        hj4 hj4Var = this.c.o;
        hj4Var.b.add((Runnable) gt0.a(new ww3(this, lg2Var), "runnable is null"));
        hj4Var.a();
    }
}
