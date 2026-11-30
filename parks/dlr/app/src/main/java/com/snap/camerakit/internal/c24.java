package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c24 extends AtomicInteger implements so1 {
    public final Object a;
    public final ku3 b;

    public c24(ku3 ku3Var, Object obj) {
        this.b = ku3Var;
        this.a = obj;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 1;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        lazySet(2);
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        lazySet(1);
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.a;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j) && compareAndSet(0, 1)) {
            ku3 ku3Var = this.b;
            ku3Var.a(this.a);
            if (get() != 2) {
                ku3Var.a();
            }
        }
    }
}
