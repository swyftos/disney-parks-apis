package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ok5 extends AtomicReference implements ku3, gc0 {
    public final long a;
    public final mu5 b;
    public final int c;
    public final int d;
    public volatile boolean e;
    public volatile t83 f;
    public long g;
    public int h;

    public ok5(mu5 mu5Var, int i, long j) {
        this.a = j;
        this.b = mu5Var;
        this.d = i;
        this.c = i >> 2;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.h == 2) {
            this.b.e();
            return;
        }
        mu5 mu5Var = this.b;
        if (mu5Var.get() == 0 && mu5Var.compareAndSet(0, 1)) {
            long j = mu5Var.j.get();
            t83 nl3Var = this.f;
            if (j == 0 || !(nl3Var == null || nl3Var.isEmpty())) {
                if (nl3Var == null) {
                    nl3Var = new nl3(mu5Var.d);
                    this.f = nl3Var;
                }
                if (!nl3Var.offer(obj)) {
                    mu5Var.a((Throwable) new i16("Inner queue full?!"));
                }
            } else {
                mu5Var.a.a(obj);
                if (j != LongCompanionObject.MAX_VALUE) {
                    mu5Var.j.decrementAndGet();
                }
                if (this.h != 1) {
                    long j2 = this.g + 1;
                    if (j2 >= this.c) {
                        this.g = 0L;
                        ((at0) get()).a(j2);
                    } else {
                        this.g = j2;
                    }
                }
            }
            if (mu5Var.decrementAndGet() == 0) {
                return;
            }
        } else {
            t83 nl3Var2 = this.f;
            if (nl3Var2 == null) {
                nl3Var2 = new nl3(mu5Var.d);
                this.f = nl3Var2;
            }
            if (!nl3Var2.offer(obj)) {
                mu5Var.a((Throwable) new i16("Inner queue full?!"));
                return;
            } else if (mu5Var.getAndIncrement() != 0) {
                return;
            }
        }
        mu5Var.f();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        xc1.a(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this, at0Var)) {
            if (at0Var instanceof so1) {
                so1 so1Var = (so1) at0Var;
                int iA = so1Var.a(7);
                if (iA == 1) {
                    this.h = iA;
                    this.f = so1Var;
                    this.e = true;
                    this.b.e();
                    return;
                }
                if (iA == 2) {
                    this.h = iA;
                    this.f = so1Var;
                }
            }
            at0Var.a(this.d);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        lazySet(xc1.CANCELLED);
        mu5 mu5Var = this.b;
        if (mu5Var.g.e(th)) {
            this.e = true;
            mu5Var.k.b();
            for (ok5 ok5Var : (ok5[]) mu5Var.i.getAndSet(mu5.r)) {
                ok5Var.getClass();
                xc1.a(ok5Var);
            }
            mu5Var.e();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.e = true;
        this.b.e();
    }
}
