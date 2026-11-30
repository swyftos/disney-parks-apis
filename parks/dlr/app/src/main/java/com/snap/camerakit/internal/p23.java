package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p23 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        if (yx4Var.q() != u16.NULL) {
            return Float.valueOf((float) yx4Var.r0());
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
        double dFloatValue = number.floatValue();
        if (!Double.isNaN(dFloatValue) && !Double.isInfinite(dFloatValue)) {
            jd0Var.m(number);
            return;
        }
        throw new IllegalArgumentException(dFloatValue + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }
}
