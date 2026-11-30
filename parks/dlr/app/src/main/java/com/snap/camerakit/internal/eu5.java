package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eu5 extends hq4 {
    public final AtomicReference c;
    public Throwable d;
    public volatile boolean e;
    public final AtomicInteger f;

    public eu5(ku3 ku3Var) {
        super(ku3Var);
        this.c = new AtomicReference();
        this.f = new AtomicInteger();
    }

    @Override // com.snap.camerakit.internal.p75
    public final void a(Object obj) {
        if (this.e || g()) {
            return;
        }
        if (obj == null) {
            d(z14.a("onNext called with a null value."));
        } else {
            this.c.set(obj);
            j();
        }
    }

    @Override // com.snap.camerakit.internal.hq4
    public final boolean f(Throwable th) {
        if (this.e || g()) {
            return false;
        }
        this.d = th;
        this.e = true;
        j();
        return true;
    }

    @Override // com.snap.camerakit.internal.hq4
    public final void h() {
        j();
    }

    @Override // com.snap.camerakit.internal.hq4
    public final void i() {
        if (this.f.getAndIncrement() == 0) {
            this.c.lazySet(null);
        }
    }

    public final void j() {
        if (this.f.getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        AtomicReference atomicReference = this.c;
        int iAddAndGet = 1;
        do {
            long j = get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    break;
                }
                if (g()) {
                    atomicReference.lazySet(null);
                    return;
                }
                boolean z = this.e;
                Object andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (z && z2) {
                    Throwable th = this.d;
                    if (th != null) {
                        c(th);
                        return;
                    } else {
                        e();
                        return;
                    }
                }
                if (z2) {
                    break;
                }
                ku3Var.a(andSet);
                j2++;
            }
            if (j2 == j) {
                if (g()) {
                    atomicReference.lazySet(null);
                    return;
                }
                boolean z3 = this.e;
                boolean z4 = atomicReference.get() == null;
                if (z3 && z4) {
                    Throwable th2 = this.d;
                    if (th2 != null) {
                        c(th2);
                        return;
                    } else {
                        e();
                        return;
                    }
                }
            }
            if (j2 != 0) {
                vl3.d(this, j2);
            }
            iAddAndGet = this.f.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.snap.camerakit.internal.hq4, com.snap.camerakit.internal.p75
    public final void a() {
        this.e = true;
        j();
    }
}
