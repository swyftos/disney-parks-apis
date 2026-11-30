package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vn2 extends AtomicReference implements p1, gc0 {
    public final /* synthetic */ by2 a;

    public vn2(by2 by2Var) {
        this.a = by2Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        by2 by2Var = this.a;
        by2Var.b.b(this);
        if (by2Var.d.e(th)) {
            by2Var.g.c();
            by2Var.b.c();
            by2Var.c.decrementAndGet();
            if (by2Var.getAndIncrement() == 0) {
                by2Var.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        iv3 iv3Var;
        by2 by2Var = this.a;
        by2Var.b.b(this);
        if (by2Var.get() == 0) {
            if (by2Var.compareAndSet(0, 1)) {
                by2Var.a.a(obj);
                boolean z = by2Var.c.decrementAndGet() == 0;
                iv3 iv3Var2 = (iv3) by2Var.f.get();
                if (z && (iv3Var2 == null || iv3Var2.isEmpty())) {
                    by2Var.d.d(by2Var.a);
                    return;
                } else if (by2Var.decrementAndGet() == 0) {
                    return;
                }
            } else {
                iv3Var = (iv3) by2Var.f.get();
                if (iv3Var == null) {
                    iv3Var = new iv3(ae2.a);
                    if (!a0.d1.a(by2Var.f, (Object) null, iv3Var)) {
                        iv3Var = (iv3) by2Var.f.get();
                    }
                }
                synchronized (iv3Var) {
                    iv3Var.offer(obj);
                }
                by2Var.c.decrementAndGet();
                if (by2Var.getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            iv3Var = (iv3) by2Var.f.get();
            if (iv3Var == null) {
                iv3Var = new iv3(ae2.a);
                if (!a0.d1.a(by2Var.f, (Object) null, iv3Var)) {
                    iv3Var = (iv3) by2Var.f.get();
                }
            }
            synchronized (iv3Var) {
                iv3Var.offer(obj);
                by2Var.c.decrementAndGet();
                if (by2Var.getAndIncrement() != 0) {
                    return;
                }
            }
        }
        by2Var.b();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }
}
