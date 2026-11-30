package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lq5 extends AtomicReference implements gc0 {
    public lq5(pg5 pg5Var) {
        super(pg5Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        pg5 pg5Var;
        if (get() == null || (pg5Var = (pg5) getAndSet(null)) == null) {
            return;
        }
        try {
            pg5Var.b();
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == null;
    }
}
