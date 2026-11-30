package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f46 extends AtomicInteger implements lp, Runnable {
    public final ik3 a;
    public final Object b;

    public f46(ik3 ik3Var, Object obj) {
        this.a = ik3Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        lazySet(1);
        return 1;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        set(3);
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        lazySet(3);
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == 3;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.a.a(this.b);
            if (get() == 2) {
                lazySet(3);
                this.a.a();
            }
        }
    }
}
