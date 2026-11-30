package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nx2 extends AtomicInteger implements ik3, gc0 {
    public final jz0 a;
    public final pq2 b;
    public final hn2 c;
    public final int d;
    public t83 e;
    public gc0 f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public int j;

    public nx2(jz0 jz0Var, pq2 pq2Var, int i) {
        this.a = jz0Var;
        this.b = pq2Var;
        this.d = i;
        this.c = new hn2(jz0Var, this);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.i) {
            return;
        }
        if (this.j == 0) {
            this.e.offer(obj);
        }
        b();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        while (!this.h) {
            if (!this.g) {
                boolean z = this.i;
                try {
                    Object objPoll = this.e.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.h = true;
                        this.a.a();
                        return;
                    }
                    if (!z2) {
                        try {
                            Object objA = this.b.a(objPoll);
                            Objects.requireNonNull(objA, "The mapper returned a null ObservableSource");
                            qo2 qo2Var = (qo2) objA;
                            this.g = true;
                            qo2Var.d(this.c);
                        } catch (Throwable th) {
                            lc4.a(th);
                            c();
                            this.e.clear();
                            this.a.a(th);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    lc4.a(th2);
                    c();
                    this.e.clear();
                    this.a.a(th2);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.e.clear();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.f, gc0Var)) {
            this.f = gc0Var;
            if (gc0Var instanceof lp) {
                lp lpVar = (lp) gc0Var;
                int iA = lpVar.a(3);
                if (iA == 1) {
                    this.j = iA;
                    this.e = lpVar;
                    this.i = true;
                    this.a.c(this);
                    b();
                    return;
                }
                if (iA == 2) {
                    this.j = iA;
                    this.e = lpVar;
                    this.a.c(this);
                    return;
                }
            }
            this.e = new iv3(this.d);
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.h;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.i) {
            ud0.g(th);
            return;
        }
        this.i = true;
        c();
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        b();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.h = true;
        hn2 hn2Var = this.c;
        hn2Var.getClass();
        d04.a(hn2Var);
        this.f.c();
        if (getAndIncrement() == 0) {
            this.e.clear();
        }
    }
}
