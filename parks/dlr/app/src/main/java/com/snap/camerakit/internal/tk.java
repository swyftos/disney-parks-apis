package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tk extends ae2 {
    public final f72 b;

    public tk(f72 f72Var) {
        this.b = f72Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        try {
            Object obj = this.b.get();
            Objects.requireNonNull(obj, "The publisher supplied is null");
            ((mx3) obj).b(ku3Var);
        } catch (Throwable th) {
            lc4.a(th);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }
}
