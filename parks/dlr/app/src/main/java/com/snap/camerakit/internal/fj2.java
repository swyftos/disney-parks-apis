package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fj2 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        u16 u16VarQ = yx4Var.q();
        if (u16VarQ != u16.NULL) {
            return u16VarQ == u16.BOOLEAN ? Boolean.toString(yx4Var.p0()) : yx4Var.b();
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.H((String) obj);
    }
}
