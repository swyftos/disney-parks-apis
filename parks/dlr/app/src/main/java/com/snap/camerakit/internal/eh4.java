package com.snap.camerakit.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class eh4 {
    public static b56 a(List list, a5 a5Var, boolean z, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z2 = z;
        vc0.j(timeUnit, "emitEmptyAfterTimeoutUnit");
        boolean zIsEmpty = list.isEmpty();
        if (xn0.a && zIsEmpty) {
            throw new AssertionError("Assertion failed");
        }
        return list.size() == 1 ? (b56) wy4.h(list) : new sb2(list, a5Var, 100L, timeUnit, z2);
    }
}
