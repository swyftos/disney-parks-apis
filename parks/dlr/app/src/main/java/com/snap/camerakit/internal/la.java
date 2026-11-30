package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class la extends AtomicReference implements gc0 {
    public final ik3 a;

    public la(ik3 ik3Var, pk pkVar) {
        this.a = ik3Var;
        lazySet(pkVar);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        pk pkVar = (pk) getAndSet(null);
        if (pkVar != null) {
            pkVar.b(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == null;
    }
}
