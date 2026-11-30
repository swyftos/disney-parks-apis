package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nn3 extends va0 {
    public final /* synthetic */ va0 a;

    public nn3(va0 va0Var) {
        this.a = va0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        return new AtomicLong(((Number) this.a.a(yx4Var)).longValue());
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        this.a.b(jd0Var, Long.valueOf(((AtomicLong) obj).get()));
    }
}
