package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Currency;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jf5 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        return Currency.getInstance(yx4Var.b());
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.H(((Currency) obj).getCurrencyCode());
    }
}
