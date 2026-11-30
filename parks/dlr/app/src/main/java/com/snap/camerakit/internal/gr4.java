package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gr4 extends wj3 {
    public final TimeUnit a;
    public final y22 b;

    public gr4(TimeUnit timeUnit, y22 y22Var) {
        this.a = timeUnit;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        gh4 gh4Var = new gh4(p1Var);
        p1Var.c(gh4Var);
        d04.a((AtomicReference) gh4Var, this.b.b(gh4Var, 250L, this.a));
    }
}
