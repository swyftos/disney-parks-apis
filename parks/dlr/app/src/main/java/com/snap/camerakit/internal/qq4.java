package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qq4 extends AtomicInteger implements ik3, gc0 {
    public static final rg4 j;
    public final ik3 a;
    public final pq2 b;
    public final int c;
    public volatile boolean e;
    public volatile boolean f;
    public gc0 g;
    public volatile long i;
    public final AtomicReference h = new AtomicReference();
    public final gu3 d = new gu3();

    static {
        rg4 rg4Var = new rg4(null, -1L, 1);
        j = rg4Var;
        d04.a(rg4Var);
    }

    public qq4(ik3 ik3Var, pq2 pq2Var, int i) {
        this.a = ik3Var;
        this.b = pq2Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        rg4 rg4Var;
        long j2 = this.i + 1;
        this.i = j2;
        rg4 rg4Var2 = (rg4) this.h.get();
        if (rg4Var2 != null) {
            d04.a(rg4Var2);
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The ObservableSource returned is null");
            qo2 qo2Var = (qo2) objA;
            rg4 rg4Var3 = new rg4(this, j2, this.c);
            do {
                rg4Var = (rg4) this.h.get();
                if (rg4Var == j) {
                    return;
                }
            } while (!a0.d1.a(this.h, rg4Var, rg4Var3));
            qo2Var.d(rg4Var3);
        } catch (Throwable th) {
            lc4.a(th);
            this.g.c();
            a(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x000e A[SYNTHETIC] */
    public final void b() {
        t83 t83Var;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        ik3 ik3Var = this.a;
        AtomicReference atomicReference = this.h;
        int iAddAndGet = 1;
        while (!this.f) {
            if (this.e) {
                boolean z = atomicReference.get() == null;
                if (((Throwable) this.d.get()) != null) {
                    this.d.d(ik3Var);
                    return;
                } else if (z) {
                    ik3Var.a();
                    return;
                }
            }
            rg4 rg4Var = (rg4) atomicReference.get();
            if (rg4Var != null && (t83Var = rg4Var.d) != null) {
                boolean z2 = false;
                while (!this.f) {
                    if (rg4Var == atomicReference.get()) {
                        if (((Throwable) this.d.get()) != null) {
                            this.d.d(ik3Var);
                            return;
                        }
                        boolean z3 = rg4Var.e;
                        try {
                            objPoll = t83Var.poll();
                        } catch (Throwable th) {
                            lc4.a(th);
                            this.d.e(th);
                            a0.d1.a(atomicReference, rg4Var, (Object) null);
                            rg4 rg4Var2 = (rg4) this.h.getAndSet(j);
                            if (rg4Var2 != null) {
                                d04.a(rg4Var2);
                            }
                            this.g.c();
                            this.e = true;
                            z2 = true;
                            objPoll = null;
                        }
                        boolean z4 = objPoll == null;
                        if (z3 && z4) {
                            a0.d1.a(atomicReference, rg4Var, (Object) null);
                        } else if (!z4) {
                            ik3Var.a(objPoll);
                        }
                        if (z2) {
                            continue;
                        }
                    }
                    z2 = true;
                    if (z2) {
                        continue;
                    }
                }
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.g, gc0Var)) {
            this.g = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.g.c();
        rg4 rg4Var = (rg4) this.h.getAndSet(j);
        if (rg4Var != null) {
            d04.a(rg4Var);
        }
        this.d.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (!this.e) {
            gu3 gu3Var = this.d;
            gu3Var.getClass();
            if (z14.d(gu3Var, th)) {
                rg4 rg4Var = (rg4) this.h.getAndSet(j);
                if (rg4Var != null) {
                    d04.a(rg4Var);
                }
                this.e = true;
                b();
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        b();
    }
}
