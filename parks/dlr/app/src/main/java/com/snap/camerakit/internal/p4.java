package com.snap.camerakit.internal;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p4 extends CountDownLatch implements ik3, gc0 {
    public Object a;
    public Throwable b;
    public gc0 c;
    public volatile boolean d;

    public p4() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.a == null) {
            this.a = obj;
            this.c.c();
            countDown();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d = true;
        gc0 gc0Var = this.c;
        if (gc0Var != null) {
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        this.c = gc0Var;
        if (this.d) {
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.a == null) {
            this.b = th;
        }
        countDown();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        countDown();
    }
}
