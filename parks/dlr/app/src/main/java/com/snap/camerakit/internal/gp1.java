package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class gp1 extends AtomicReference implements gc0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp1(Object obj) {
        super(obj);
        Objects.requireNonNull(obj, "value is null");
    }

    public abstract void a(Object obj);

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == null;
    }
}
