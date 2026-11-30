package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o83 implements se1 {
    public final xc a;
    public final ns5 b;
    public k80 c;
    public se1 d;
    public boolean e = true;
    public boolean f;

    public o83(ns5 ns5Var, dn5 dn5Var) {
        this.b = ns5Var;
        this.a = new xc(dn5Var);
    }

    @Override // com.snap.camerakit.internal.se1
    public final hb3 a() {
        se1 se1Var = this.d;
        return se1Var != null ? se1Var.a() : this.a.e;
    }

    @Override // com.snap.camerakit.internal.se1
    public final long b() {
        if (this.e) {
            return this.a.b();
        }
        se1 se1Var = this.d;
        se1Var.getClass();
        return se1Var.b();
    }

    @Override // com.snap.camerakit.internal.se1
    public final void m(hb3 hb3Var) {
        se1 se1Var = this.d;
        if (se1Var != null) {
            se1Var.m(hb3Var);
            hb3Var = this.d.a();
        }
        this.a.m(hb3Var);
    }
}
