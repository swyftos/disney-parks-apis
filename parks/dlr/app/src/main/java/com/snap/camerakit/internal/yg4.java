package com.snap.camerakit.internal;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yg4 extends wj3 implements q25 {
    public final bd4 a;
    public final e21 b = new e21();

    public yg4(bd4 bd4Var) {
        this.a = bd4Var;
    }

    @Override // com.snap.camerakit.internal.q25
    public final bd4 a() {
        return new vt3(this.a, this.b);
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        try {
            Object obj = this.b.get();
            er3 er3Var = z14.a;
            this.a.d(new y44(p1Var, (Collection) obj));
        } catch (Throwable th) {
            lc4.a(th);
            p1Var.c(m16.INSTANCE);
            p1Var.a(th);
        }
    }
}
