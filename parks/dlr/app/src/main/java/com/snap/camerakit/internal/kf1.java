package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kf1 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        u16 u16VarQ = yx4Var.q();
        if (u16VarQ != u16.NULL) {
            return u16VarQ == u16.STRING ? Boolean.valueOf(Boolean.parseBoolean(yx4Var.b())) : Boolean.valueOf(yx4Var.p0());
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.c((Boolean) obj);
    }
}
