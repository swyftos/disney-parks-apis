package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v52 extends ae2 {
    public final y22 b;
    public final long c;
    public final TimeUnit d;

    public v52(long j, TimeUnit timeUnit, y22 y22Var) {
        this.c = j;
        this.d = timeUnit;
        this.b = y22Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        lv1 lv1Var = new lv1(ku3Var);
        ku3Var.d(lv1Var);
        gc0 gc0VarB = this.b.b(lv1Var, this.c, this.d);
        if (a0.d1.a(lv1Var, (Object) null, gc0VarB) || lv1Var.get() != d04.DISPOSED) {
            return;
        }
        gc0VarB.c();
    }
}
