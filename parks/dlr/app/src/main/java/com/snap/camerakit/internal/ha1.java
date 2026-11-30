package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ha1 extends lm {
    public Object b;
    public Object c;
    public final /* synthetic */ nk1 d;
    public final /* synthetic */ rp3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha1(nk1 nk1Var, rp3 rp3Var, nd0 nd0Var) {
        super(nd0Var);
        this.d = nk1Var;
        this.e = rp3Var;
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        f().c(new j01(this.d, p30Var, this, this.e, jg1Var), jg1Var);
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void d(Object obj) {
        vc0.j(obj, "message");
        this.b = obj;
        this.a.d(obj);
    }
}
