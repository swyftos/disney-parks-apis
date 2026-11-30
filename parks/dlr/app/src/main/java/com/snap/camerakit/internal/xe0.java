package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xe0 implements d03 {
    public final d83 a;
    public final i85 b;
    public final op3 c;
    public final fv3 d;

    public xe0(d83 d83Var, i85 i85Var, op3 op3Var) {
        s9 s9Var = s9.i;
        this.a = d83Var;
        this.b = i85Var;
        this.c = op3Var;
        this.d = s9Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        ou5 ou5VarW0 = this.c.e().w0(new a50(this));
        kr5 kr5Var = new kr5();
        ou5VarW0.m(kr5Var);
        return kr5Var;
    }
}
