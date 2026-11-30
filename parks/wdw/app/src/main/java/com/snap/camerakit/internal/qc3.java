package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class qc3 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return Long.valueOf(yx4Var.I0());
        }
        yx4Var.N0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            jd0Var.X();
        } else {
            jd0Var.H(number.toString());
        }
    }
}
