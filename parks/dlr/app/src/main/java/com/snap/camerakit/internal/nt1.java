package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nt1 extends AtomicReference implements k41, gc0 {
    public final /* synthetic */ z32 a;

    public nt1(z32 z32Var) {
        this.a = z32Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        z32 z32Var = this.a;
        z32Var.b.b(this);
        if (z32Var.d.e(th)) {
            z32Var.g.c();
            z32Var.b.c();
            z32Var.c.decrementAndGet();
            if (z32Var.getAndIncrement() == 0) {
                z32Var.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        iv3 iv3Var;
        z32 z32Var = this.a;
        z32Var.b.b(this);
        if (z32Var.get() == 0) {
            if (z32Var.compareAndSet(0, 1)) {
                z32Var.a.a(obj);
                boolean z = z32Var.c.decrementAndGet() == 0;
                iv3 iv3Var2 = (iv3) z32Var.f.get();
                if (z && (iv3Var2 == null || iv3Var2.isEmpty())) {
                    z32Var.d.d(z32Var.a);
                    return;
                } else if (z32Var.decrementAndGet() == 0) {
                    return;
                }
            } else {
                iv3Var = (iv3) z32Var.f.get();
                if (iv3Var == null) {
                    iv3Var = new iv3(ae2.a);
                    if (!a0.d1.a(z32Var.f, (Object) null, iv3Var)) {
                        iv3Var = (iv3) z32Var.f.get();
                    }
                }
                synchronized (iv3Var) {
                    iv3Var.offer(obj);
                }
                z32Var.c.decrementAndGet();
                if (z32Var.getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            iv3Var = (iv3) z32Var.f.get();
            if (iv3Var == null) {
                iv3Var = new iv3(ae2.a);
                if (!a0.d1.a(z32Var.f, (Object) null, iv3Var)) {
                    iv3Var = (iv3) z32Var.f.get();
                }
            }
            synchronized (iv3Var) {
                iv3Var.offer(obj);
                z32Var.c.decrementAndGet();
                if (z32Var.getAndIncrement() != 0) {
                    return;
                }
            }
        }
        z32Var.b();
    }

    @Override // com.snap.camerakit.internal.k41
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

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        z32 z32Var = this.a;
        z32Var.b.b(this);
        if (z32Var.get() == 0) {
            if (z32Var.compareAndSet(0, 1)) {
                boolean z = z32Var.c.decrementAndGet() == 0;
                iv3 iv3Var = (iv3) z32Var.f.get();
                if (z && (iv3Var == null || iv3Var.isEmpty())) {
                    z32Var.d.d(z32Var.a);
                    return;
                } else {
                    if (z32Var.decrementAndGet() == 0) {
                        return;
                    }
                    z32Var.b();
                    return;
                }
            }
        }
        z32Var.c.decrementAndGet();
        if (z32Var.getAndIncrement() == 0) {
            z32Var.b();
        }
    }
}
