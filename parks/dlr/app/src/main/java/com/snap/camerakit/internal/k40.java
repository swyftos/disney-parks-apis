package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k40 extends va0 {
    public static final gj b = new gj(new k40(ky1.LAZILY_PARSED_NUMBER));
    public final ky1 a;

    public k40(ky1 ky1Var) {
        this.a = ky1Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        u16 u16VarQ = yx4Var.q();
        int i = tt.a[u16VarQ.ordinal()];
        if (i == 1) {
            yx4Var.J0();
            return null;
        }
        if (i == 2 || i == 3) {
            return this.a.a(yx4Var);
        }
        throw new sr5("Expecting number, got: " + u16VarQ);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.m((Number) obj);
    }
}
