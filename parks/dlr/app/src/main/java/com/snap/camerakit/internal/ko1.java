package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ko1 extends wj0 {
    public final f72 a;

    public ko1(f72 f72Var) {
        this.a = f72Var;
    }

    @Override // com.snap.camerakit.internal.wj0
    public final void l(k41 k41Var) {
        try {
            Object obj = this.a.get();
            Objects.requireNonNull(obj, "The maybeSupplier returned a null MaybeSource");
            ((wj0) ((at2) obj)).i(k41Var);
        } catch (Throwable th) {
            lc4.a(th);
            k41Var.c(m16.INSTANCE);
            k41Var.a(th);
        }
    }
}
