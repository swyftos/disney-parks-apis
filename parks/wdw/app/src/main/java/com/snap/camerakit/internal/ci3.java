package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes31.dex */
public final class ci3 extends va0 {
    public static final gx2 c = new gx2(ky1.DOUBLE);
    public final rk4 a;
    public final ky1 b;

    public ci3(rk4 rk4Var, ky1 ky1Var) {
        this.a = rk4Var;
        this.b = ky1Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        switch (z63.a[yx4Var.q().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                yx4Var.U();
                while (yx4Var.q0()) {
                    arrayList.add(a(yx4Var));
                }
                yx4Var.m0();
                return arrayList;
            case 2:
                d3 d3Var = new d3();
                yx4Var.d0();
                while (yx4Var.q0()) {
                    d3Var.put(yx4Var.L0(), a(yx4Var));
                }
                yx4Var.n0();
                return d3Var;
            case 3:
                return yx4Var.b();
            case 4:
                return this.b.a(yx4Var);
            case 5:
                return Boolean.valueOf(yx4Var.y0());
            case 6:
                yx4Var.N0();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        if (obj == null) {
            jd0Var.X();
            return;
        }
        rk4 rk4Var = this.a;
        Class<?> cls = obj.getClass();
        rk4Var.getClass();
        va0 va0VarA = rk4Var.a(new np5(cls));
        if (!(va0VarA instanceof ci3)) {
            va0VarA.b(jd0Var, obj);
        } else {
            jd0Var.M();
            jd0Var.U();
        }
    }
}
