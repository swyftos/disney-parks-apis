package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class il1 extends wo4 {
    public final lz1 c;
    public final rl3 d;

    public il1(ae2 ae2Var, rl3 rl3Var, lz1 lz1Var) {
        super(ae2Var);
        this.c = lz1Var;
        this.d = rl3Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        try {
            Object obj = this.d.a;
            Objects.requireNonNull(obj, "The seed supplied is null");
            this.b.u(new bb1(ku3Var, this.c, obj, ae2.a));
        } catch (Throwable th) {
            lc4.a(th);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }
}
