package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ad2 extends AtomicInteger implements ik3, gc0 {
    public final ik3 a;
    public final pq2 b;
    public final int c;
    public final gu3 d = new gu3();
    public final l32 e;
    public final boolean f;
    public t83 g;
    public gc0 h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public int l;

    public ad2(ik3 ik3Var, pq2 pq2Var, int i, boolean z) {
        this.a = ik3Var;
        this.b = pq2Var;
        this.c = i;
        this.f = z;
        this.e = new l32(ik3Var, this);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.l == 0) {
            this.g.offer(obj);
        }
        b();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        ik3 ik3Var = this.a;
        t83 t83Var = this.g;
        gu3 gu3Var = this.d;
        while (true) {
            if (!this.i) {
                if (this.k) {
                    t83Var.clear();
                    return;
                }
                if (!this.f && ((Throwable) gu3Var.get()) != null) {
                    t83Var.clear();
                    this.k = true;
                    gu3Var.d(ik3Var);
                    return;
                }
                boolean z = this.j;
                try {
                    Object objPoll = t83Var.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.k = true;
                        gu3Var.d(ik3Var);
                        return;
                    }
                    if (!z2) {
                        try {
                            Object objA = this.b.a(objPoll);
                            Objects.requireNonNull(objA, "The mapper returned a null ObservableSource");
                            qo2 qo2Var = (qo2) objA;
                            if (qo2Var instanceof f72) {
                                try {
                                    Object obj = ((f72) qo2Var).get();
                                    if (obj != null && !this.k) {
                                        ik3Var.a(obj);
                                    }
                                } catch (Throwable th) {
                                    lc4.a(th);
                                    gu3Var.e(th);
                                }
                            } else {
                                this.i = true;
                                qo2Var.d(this.e);
                            }
                        } catch (Throwable th2) {
                            lc4.a(th2);
                            this.k = true;
                            this.h.c();
                            t83Var.clear();
                            gu3Var.e(th2);
                            gu3Var.d(ik3Var);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    lc4.a(th3);
                    this.k = true;
                    this.h.c();
                    gu3Var.e(th3);
                    gu3Var.d(ik3Var);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.h, gc0Var)) {
            this.h = gc0Var;
            if (gc0Var instanceof lp) {
                lp lpVar = (lp) gc0Var;
                int iA = lpVar.a(3);
                if (iA == 1) {
                    this.l = iA;
                    this.g = lpVar;
                    this.j = true;
                    this.a.c(this);
                    b();
                    return;
                }
                if (iA == 2) {
                    this.l = iA;
                    this.g = lpVar;
                    this.a.c(this);
                    return;
                }
            }
            this.g = new iv3(this.c);
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.k;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d.e(th)) {
            this.j = true;
            b();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.j = true;
        b();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.k = true;
        this.h.c();
        l32 l32Var = this.e;
        l32Var.getClass();
        d04.a(l32Var);
        this.d.a();
    }
}
