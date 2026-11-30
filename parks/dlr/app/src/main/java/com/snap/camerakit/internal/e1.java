package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e1 extends AtomicReference implements k41, gc0 {
    public final /* synthetic */ wa a;

    public e1(wa waVar) {
        this.a = waVar;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        wa waVar = this.a;
        waVar.d.b(this);
        if (waVar.f.e(th)) {
            waVar.i.b();
            waVar.d.c();
            waVar.e.decrementAndGet();
            if (waVar.getAndIncrement() == 0) {
                waVar.c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        iv3 iv3Var;
        wa waVar = this.a;
        waVar.d.b(this);
        if (waVar.get() == 0) {
            if (waVar.compareAndSet(0, 1)) {
                boolean z = waVar.e.decrementAndGet() == 0;
                if (waVar.c.get() != 0) {
                    waVar.a.a(obj);
                    iv3 iv3Var2 = (iv3) waVar.h.get();
                    if (z && (iv3Var2 == null || iv3Var2.isEmpty())) {
                        waVar.f.b(waVar.a);
                        return;
                    } else {
                        vl3.d(waVar.c, 1L);
                        if (waVar.b != Integer.MAX_VALUE) {
                            waVar.i.a(1L);
                        }
                    }
                } else {
                    iv3 iv3Var3 = (iv3) waVar.h.get();
                    if (iv3Var3 == null) {
                        iv3Var3 = new iv3(ae2.a);
                        if (!a0.d1.a(waVar.h, (Object) null, iv3Var3)) {
                            iv3Var3 = (iv3) waVar.h.get();
                        }
                    }
                    synchronized (iv3Var3) {
                        iv3Var3.offer(obj);
                    }
                }
                if (waVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                iv3Var = (iv3) waVar.h.get();
                if (iv3Var == null) {
                    iv3Var = new iv3(ae2.a);
                    if (!a0.d1.a(waVar.h, (Object) null, iv3Var)) {
                        iv3Var = (iv3) waVar.h.get();
                    }
                }
                synchronized (iv3Var) {
                    iv3Var.offer(obj);
                }
                waVar.e.decrementAndGet();
                if (waVar.getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            iv3Var = (iv3) waVar.h.get();
            if (iv3Var == null) {
                iv3Var = new iv3(ae2.a);
                if (!a0.d1.a(waVar.h, (Object) null, iv3Var)) {
                    iv3Var = (iv3) waVar.h.get();
                }
            }
            synchronized (iv3Var) {
                iv3Var.offer(obj);
                waVar.e.decrementAndGet();
                if (waVar.getAndIncrement() != 0) {
                    return;
                }
            }
        }
        waVar.c();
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
        wa waVar = this.a;
        waVar.d.b(this);
        if (waVar.get() == 0) {
            if (waVar.compareAndSet(0, 1)) {
                boolean z = waVar.e.decrementAndGet() == 0;
                iv3 iv3Var = (iv3) waVar.h.get();
                if (z && (iv3Var == null || iv3Var.isEmpty())) {
                    waVar.f.b(waVar.a);
                    return;
                }
                if (waVar.b != Integer.MAX_VALUE) {
                    waVar.i.a(1L);
                }
                if (waVar.decrementAndGet() == 0) {
                    return;
                }
                waVar.c();
                return;
            }
        }
        waVar.e.decrementAndGet();
        if (waVar.b != Integer.MAX_VALUE) {
            waVar.i.a(1L);
        }
        if (waVar.getAndIncrement() == 0) {
            waVar.c();
        }
    }
}
