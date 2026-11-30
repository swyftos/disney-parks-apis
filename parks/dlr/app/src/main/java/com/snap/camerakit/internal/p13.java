package com.snap.camerakit.internal;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p13 extends ms3 {
    public final d86 j;
    public final int k;
    public final HashMap l;
    public final HashMap m;

    public p13(c45 c45Var, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.j = new d86(c45Var, false);
        this.k = i;
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // com.snap.camerakit.internal.ln
    public final kz1 a(i6 i6Var, si3 si3Var, long j) {
        if (this.k == Integer.MAX_VALUE) {
            return this.j.a(i6Var, si3Var, j);
        }
        i6 i6VarB = i6Var.b(xh3.t(i6Var.a));
        this.l.put(i6VarB, i6Var);
        ge5 ge5VarT = this.j.a(i6VarB, si3Var, j);
        this.m.put(ge5VarT, i6VarB);
        return ge5VarT;
    }

    @Override // com.snap.camerakit.internal.ln
    public final void e(kz1 kz1Var) {
        this.j.e(kz1Var);
        i6 i6Var = (i6) this.m.remove(kz1Var);
        if (i6Var != null) {
            this.l.remove(i6Var);
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public final void f(il4 il4Var) {
        this.i = il4Var;
        this.h = up3.i(null);
        p(this.j);
    }

    @Override // com.snap.camerakit.internal.ln
    public final ps2 j() {
        return this.k != Integer.MAX_VALUE ? new rr2(this.j.n, this.k) : new eh2(this.j.n);
    }

    @Override // com.snap.camerakit.internal.ln
    public final jv4 l() {
        return this.j.j.l();
    }

    @Override // com.snap.camerakit.internal.ms3
    public final i6 o(i6 i6Var) {
        return this.k != Integer.MAX_VALUE ? (i6) this.l.get(i6Var) : i6Var;
    }

    @Override // com.snap.camerakit.internal.ms3
    public final void r(Object obj, ps2 ps2Var) {
        ps2 rr2Var = this.k != Integer.MAX_VALUE ? new rr2(ps2Var, this.k) : new eh2(ps2Var);
        this.f = rr2Var;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((kg) it.next()).a(this, rr2Var);
        }
    }
}
