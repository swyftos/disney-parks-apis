package com.snap.camerakit.internal;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rt4 extends m53 {
    public final /* synthetic */ lo a;

    public rt4(lo loVar) {
        this.a = loVar;
    }

    @Override // com.snap.camerakit.internal.m53
    public final nd0 e(rp3 rp3Var, v41 v41Var) {
        wn1 wn1Var = this.a.d;
        Logger logger = wn1.e0;
        wn1Var.getClass();
        Executor executor = v41Var.b;
        if (executor == null) {
            executor = wn1Var.j;
        }
        wn1 wn1Var2 = this.a.d;
        em2 em2Var = new em2(rp3Var, executor, v41Var, wn1Var2.c0, wn1Var2.K ? null : this.a.d.h.a.e(), this.a.d.N);
        this.a.d.getClass();
        wn1 wn1Var3 = this.a.d;
        em2Var.o = wn1Var3.p;
        em2Var.p = wn1Var3.q;
        return em2Var;
    }

    @Override // com.snap.camerakit.internal.m53
    public final String f() {
        return this.a.b;
    }
}
