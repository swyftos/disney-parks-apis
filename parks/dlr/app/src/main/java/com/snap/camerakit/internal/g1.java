package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g1 extends AtomicInteger implements ik3, gc0 {
    public static final l46 h = new l46(null);
    public final ik3 a;
    public final iw3 b;
    public final gu3 c;
    public final AtomicReference d;
    public gc0 e;
    public volatile boolean f;
    public volatile boolean g;

    public g1(ik3 ik3Var) {
        iw3 iw3Var = iw3.a;
        this.a = ik3Var;
        this.b = iw3Var;
        this.c = new gu3();
        this.d = new AtomicReference();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        l46 l46Var;
        l46 l46Var2 = (l46) this.d.get();
        if (l46Var2 != null) {
            d04.a(l46Var2);
        }
        try {
            at2 at2Var = (at2) this.b.a(obj);
            l46 l46Var3 = new l46(this);
            do {
                l46Var = (l46) this.d.get();
                if (l46Var == h) {
                    return;
                }
            } while (!a0.d1.a(this.d, l46Var, l46Var3));
            ((wj0) at2Var).i(l46Var3);
        } catch (Throwable th) {
            lc4.a(th);
            this.e.c();
            this.d.getAndSet(h);
            a(th);
        }
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        ik3 ik3Var = this.a;
        gu3 gu3Var = this.c;
        AtomicReference atomicReference = this.d;
        int iAddAndGet = 1;
        while (!this.g) {
            if (gu3Var.get() != null) {
                gu3Var.d(ik3Var);
                return;
            }
            boolean z = this.f;
            l46 l46Var = (l46) atomicReference.get();
            boolean z2 = l46Var == null;
            if (z && z2) {
                gu3Var.d(ik3Var);
                return;
            } else if (z2 || l46Var.b == null) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                a0.d1.a(atomicReference, l46Var, (Object) null);
                ik3Var.a(l46Var.b);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.e, gc0Var)) {
            this.e = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.g = true;
        this.e.c();
        AtomicReference atomicReference = this.d;
        l46 l46Var = h;
        l46 l46Var2 = (l46) atomicReference.getAndSet(l46Var);
        if (l46Var2 != null && l46Var2 != l46Var) {
            d04.a(l46Var2);
        }
        this.c.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.c.e(th)) {
            AtomicReference atomicReference = this.d;
            l46 l46Var = h;
            l46 l46Var2 = (l46) atomicReference.getAndSet(l46Var);
            if (l46Var2 != null && l46Var2 != l46Var) {
                d04.a(l46Var2);
            }
            this.f = true;
            b();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.f = true;
        b();
    }
}
