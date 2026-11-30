package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class q11 extends t30 {
    public final t30 a;

    public q11(t30 t30Var) {
        this.a = t30Var;
    }

    @Override // com.snap.camerakit.internal.t30
    public String a() {
        return this.a.a();
    }

    @Override // com.snap.camerakit.internal.t30
    public void b(si siVar) {
        this.a.b(siVar);
    }

    @Override // com.snap.camerakit.internal.t30
    public final void c() {
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.t30
    public void d() {
        this.a.d();
    }

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(this.a, "delegate").toString();
    }
}
