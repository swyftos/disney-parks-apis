package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class op1 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return Boolean.valueOf(yx4Var.b());
        }
        yx4Var.N0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Boolean bool = (Boolean) obj;
        jd0Var.H(bool == null ? "null" : bool.toString());
    }
}
