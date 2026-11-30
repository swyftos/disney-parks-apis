package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z32 extends AtomicInteger implements ik3, gc0 {
    public final ik3 a;
    public final pq2 e;
    public gc0 g;
    public volatile boolean h;
    public final nj1 b = new nj1();
    public final gu3 d = new gu3();
    public final AtomicInteger c = new AtomicInteger(1);
    public final AtomicReference f = new AtomicReference();

    public z32(ik3 ik3Var, pq2 pq2Var) {
        this.a = ik3Var;
        this.e = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        try {
            Object objA = this.e.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null MaybeSource");
            at2 at2Var = (at2) objA;
            this.c.getAndIncrement();
            nt1 nt1Var = new nt1(this);
            if (this.h || !this.b.a(nt1Var)) {
                return;
            }
            ((wj0) at2Var).i(nt1Var);
        } catch (Throwable th) {
            lc4.a(th);
            this.g.c();
            a(th);
        }
    }

    public final void b() {
        ik3 ik3Var = this.a;
        AtomicInteger atomicInteger = this.c;
        AtomicReference atomicReference = this.f;
        int iAddAndGet = 1;
        while (!this.h) {
            if (((Throwable) this.d.get()) != null) {
                iv3 iv3Var = (iv3) this.f.get();
                if (iv3Var != null) {
                    iv3Var.clear();
                }
                this.d.d(ik3Var);
                return;
            }
            boolean z = atomicInteger.get() == 0;
            iv3 iv3Var2 = (iv3) atomicReference.get();
            Object objPoll = iv3Var2 != null ? iv3Var2.poll() : null;
            boolean z2 = objPoll == null;
            if (z && z2) {
                this.d.d(ik3Var);
                return;
            } else if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                ik3Var.a(objPoll);
            }
        }
        iv3 iv3Var3 = (iv3) this.f.get();
        if (iv3Var3 != null) {
            iv3Var3.clear();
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
        return this.h;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.h = true;
        this.g.c();
        this.b.c();
        this.d.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.c.decrementAndGet();
        if (this.d.e(th)) {
            this.b.c();
            if (getAndIncrement() == 0) {
                b();
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.c.decrementAndGet();
        if (getAndIncrement() == 0) {
            b();
        }
    }
}
