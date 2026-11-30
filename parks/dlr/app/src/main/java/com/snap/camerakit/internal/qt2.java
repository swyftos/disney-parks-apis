package com.snap.camerakit.internal;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qt2 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        try {
            return new BigDecimal(yx4Var.b());
        } catch (NumberFormatException e) {
            throw new sr5(e);
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.m((BigDecimal) obj);
    }
}
