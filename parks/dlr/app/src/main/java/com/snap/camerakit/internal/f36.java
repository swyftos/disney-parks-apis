package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f36 extends bd4 {
    public final f72 a;

    public f36(f72 f72Var) {
        this.a = f72Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            Object obj = this.a.get();
            Objects.requireNonNull(obj, "The supplier returned a null ObservableSource");
            ((qo2) obj).d(ik3Var);
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
