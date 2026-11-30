package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qa5 extends wj3 {
    public final f72 a;

    public qa5(f72 f72Var) {
        this.a = f72Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        try {
            Object obj = this.a.get();
            Objects.requireNonNull(obj, "The singleSupplier returned a null SingleSource");
            ((dl1) obj).d(p1Var);
        } catch (Throwable th) {
            lc4.a(th);
            p1Var.c(m16.INSTANCE);
            p1Var.a(th);
        }
    }
}
