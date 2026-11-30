package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xt2 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        try {
            return new AtomicInteger(yx4Var.v0());
        } catch (NumberFormatException e) {
            throw new sr5(e);
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        jd0Var.u(((AtomicInteger) obj).get());
    }
}
