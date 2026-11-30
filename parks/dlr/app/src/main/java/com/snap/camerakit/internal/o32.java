package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o32 extends AtomicInteger implements ku3, gc0 {
    public final j73 a;
    public final int b;
    public at0 e;
    public final nj1 d = new nj1();
    public final gu3 c = new gu3();

    public o32(j73 j73Var, int i) {
        this.a = j73Var;
        this.b = i;
        lazySet(1);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        getAndIncrement();
        bt1 bt1Var = new bt1(this);
        this.d.a(bt1Var);
        ((ep4) ((kz4) obj)).m(bt1Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.e.b();
        this.d.c();
        this.c.a();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.e, at0Var)) {
            this.e = at0Var;
            this.a.c(this);
            int i = this.b;
            if (i == Integer.MAX_VALUE) {
                at0Var.a(LongCompanionObject.MAX_VALUE);
            } else {
                at0Var.a(i);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.b;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.d.c();
        if (!this.c.e(th) || getAndSet(0) <= 0) {
            return;
        }
        this.c.c(this.a);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (decrementAndGet() == 0) {
            this.c.c(this.a);
        }
    }
}
