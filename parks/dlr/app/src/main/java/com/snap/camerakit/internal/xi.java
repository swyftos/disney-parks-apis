package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xi extends AtomicReference implements Runnable, gc0 {
    public final lu a;
    public final lu b;

    public xi(Runnable runnable) {
        super(runnable);
        this.a = new lu();
        this.b = new lu();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (getAndSet(null) != null) {
            lu luVar = this.a;
            luVar.getClass();
            d04.a((AtomicReference) luVar);
            lu luVar2 = this.b;
            luVar2.getClass();
            d04.a((AtomicReference) luVar2);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = (Runnable) get();
        if (runnable != null) {
            try {
                try {
                    runnable.run();
                    lazySet(null);
                    this.a.lazySet(d04.DISPOSED);
                    lu luVar = this.b;
                } finally {
                    lazySet(null);
                    this.a.lazySet(d04.DISPOSED);
                    this.b.lazySet(d04.DISPOSED);
                }
            } catch (Throwable th) {
                ud0.g(th);
                throw th;
            }
        }
    }
}
