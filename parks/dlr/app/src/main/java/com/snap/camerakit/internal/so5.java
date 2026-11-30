package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class so5 {
    public final int a;
    public final km4[] b;
    public final ji0[] c;
    public final a92 d;
    public final hn3 e;

    public so5(km4[] km4VarArr, ji0[] ji0VarArr, a92 a92Var, hn3 hn3Var) {
        this.b = km4VarArr;
        this.c = (ji0[]) ji0VarArr.clone();
        this.d = a92Var;
        this.e = hn3Var;
        this.a = km4VarArr.length;
    }

    public final boolean a(int i) {
        return this.b[i] != null;
    }
}
