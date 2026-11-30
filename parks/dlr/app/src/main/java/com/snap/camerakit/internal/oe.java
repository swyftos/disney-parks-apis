package com.snap.camerakit.internal;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oe extends CountDownLatch implements p1, j73, k41 {
    public Object a;
    public Throwable b;
    public gc0 c;
    public volatile boolean d;

    public oe() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.b = th;
        countDown();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a = obj;
        countDown();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.c = gc0Var;
        if (this.d) {
            gc0Var.c();
        }
    }

    public final Object d() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                this.d = true;
                gc0 gc0Var = this.c;
                if (gc0Var != null) {
                    gc0Var.c();
                }
                throw z14.b(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw z14.b(th);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        countDown();
    }
}
