package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k70 extends p30 {
    public final p30 a;

    public k70(p30 p30Var) {
        this.a = p30Var;
    }

    @Override // com.snap.camerakit.internal.p30
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.p30
    public void b(jg1 jg1Var) {
        this.a.b(jg1Var);
    }

    @Override // com.snap.camerakit.internal.p30
    public void c(lg2 lg2Var, jg1 jg1Var) {
        this.a.c(lg2Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.p30
    public void d(Object obj) {
        this.a.d(obj);
    }

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(this.a, "delegate").toString();
    }
}
