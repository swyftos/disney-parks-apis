package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ss2 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return Double.valueOf(yx4Var.r0());
        }
        yx4Var.J0();
        return null;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            jd0Var.W();
            return;
        }
        double dDoubleValue = number.doubleValue();
        if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
            jd0Var.m(number);
            return;
        }
        throw new IllegalArgumentException(dDoubleValue + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }
}
