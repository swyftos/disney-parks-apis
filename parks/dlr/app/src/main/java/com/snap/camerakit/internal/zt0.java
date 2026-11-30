package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zt0 implements Comparable {
    public final boolean a;
    public final boolean b;

    public zt0(th4 th4Var, int i) {
        this.a = (th4Var.d & 1) != 0;
        this.b = zh2.g(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zt0 zt0Var = (zt0) obj;
        return fi3.g(z31.a(this.b, zt0Var.b)).e(this.a, zt0Var.a).a();
    }
}
