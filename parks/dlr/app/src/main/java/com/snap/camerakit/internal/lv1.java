package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lv1 extends AtomicReference implements at0, Runnable {
    public final ku3 a;
    public volatile boolean b;

    public lv1(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            this.b = true;
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        d04.a((AtomicReference) this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() != d04.DISPOSED) {
            if (!this.b) {
                lazySet(m16.INSTANCE);
                this.a.a((Throwable) new i16("Can't deliver value due to lack of requests"));
            } else {
                this.a.a((Object) 0L);
                lazySet(m16.INSTANCE);
                this.a.a();
            }
        }
    }
}
