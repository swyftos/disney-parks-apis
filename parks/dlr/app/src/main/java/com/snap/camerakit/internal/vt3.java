package com.snap.camerakit.internal;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vt3 extends dz0 {
    public final e21 b;

    public vt3(bd4 bd4Var, e21 e21Var) {
        super(bd4Var);
        this.b = e21Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            Object obj = this.b.get();
            er3 er3Var = z14.a;
            this.a.d(new ck3(ik3Var, (Collection) obj));
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
