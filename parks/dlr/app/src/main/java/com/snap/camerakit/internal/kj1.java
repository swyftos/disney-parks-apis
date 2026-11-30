package com.snap.camerakit.internal;

import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kj1 extends dz0 {
    public final t03 b;

    public kj1(bd4 bd4Var, t03 t03Var) {
        super(bd4Var);
        this.b = t03Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            this.b.getClass();
            HashSet hashSet = new HashSet();
            er3 er3Var = z14.a;
            this.a.d(new f91(ik3Var, hashSet));
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
