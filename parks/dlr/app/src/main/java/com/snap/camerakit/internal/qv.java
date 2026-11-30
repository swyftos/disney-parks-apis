package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qv extends dz0 {
    public final n3 b;
    public final rl3 c;

    public qv(bd4 bd4Var, rl3 rl3Var, n3 n3Var) {
        super(bd4Var);
        this.b = n3Var;
        this.c = rl3Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            Object obj = this.c.a;
            Objects.requireNonNull(obj, "The seed supplied is null");
            this.a.d(new dl(ik3Var, this.b, obj));
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
