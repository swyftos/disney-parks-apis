package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eo5 extends qb1 {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public eo5(ps2 ps2Var, Object obj, Object obj2) {
        super(ps2Var);
        this.c = obj;
        this.d = obj2;
    }

    @Override // com.snap.camerakit.internal.qb1, com.snap.camerakit.internal.ps2
    public final int d(Object obj) {
        Object obj2;
        ps2 ps2Var = this.b;
        if (e.equals(obj) && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return ps2Var.d(obj);
    }

    @Override // com.snap.camerakit.internal.qb1, com.snap.camerakit.internal.ps2
    public final dy1 h(int i, dy1 dy1Var, boolean z) {
        this.b.h(i, dy1Var, z);
        if (up3.p(dy1Var.b, this.d) && z) {
            dy1Var.b = e;
        }
        return dy1Var;
    }

    @Override // com.snap.camerakit.internal.qb1, com.snap.camerakit.internal.ps2
    public final di2 j(int i, di2 di2Var, long j) {
        this.b.j(i, di2Var, j);
        if (up3.p(di2Var.a, this.c)) {
            di2Var.a = di2.p;
        }
        return di2Var;
    }

    @Override // com.snap.camerakit.internal.qb1, com.snap.camerakit.internal.ps2
    public final Object k(int i) {
        Object objK = this.b.k(i);
        return up3.p(objK, this.d) ? e : objK;
    }
}
