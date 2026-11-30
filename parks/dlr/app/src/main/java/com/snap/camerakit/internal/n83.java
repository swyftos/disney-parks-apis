package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n83 extends AtomicReference implements p1, gc0 {
    public final mo2 a;
    public final mo2 b;

    public n83(mo2 mo2Var, mo2 mo2Var2) {
        this.a = mo2Var;
        this.b = mo2Var2;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        lazySet(d04.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            lc4.a(th2);
            ud0.g(new xx2(Arrays.asList(th, th2)));
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        lazySet(d04.DISPOSED);
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }
}
