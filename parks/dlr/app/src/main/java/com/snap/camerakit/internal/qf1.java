package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qf1 extends ta1 {
    public final iv3 b;
    public volatile boolean e;
    public Throwable f;
    public volatile boolean h;
    public boolean l;
    public final AtomicReference c = new AtomicReference(null);
    public final boolean d = true;
    public final AtomicReference g = new AtomicReference();
    public final AtomicBoolean i = new AtomicBoolean();
    public final o51 j = new o51(this);
    public final AtomicLong k = new AtomicLong();

    public qf1(int i) {
        this.b = new iv3(i);
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (this.i.get() || !this.i.compareAndSet(false, true)) {
            IllegalStateException illegalStateException = new IllegalStateException("This processor allows only a single Subscriber");
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a((Throwable) illegalStateException);
        } else {
            ku3Var.d(this.j);
            this.g.set(ku3Var);
            if (this.h) {
                this.g.lazySet(null);
            } else {
                J();
            }
        }
    }

    public final boolean I(boolean z, boolean z2, boolean z3, pi0 pi0Var, iv3 iv3Var) {
        if (this.h) {
            iv3Var.clear();
            this.g.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f != null) {
            iv3Var.clear();
            this.g.lazySet(null);
            pi0Var.a(this.f);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f;
        this.g.lazySet(null);
        if (th != null) {
            pi0Var.a(th);
        } else {
            pi0Var.a();
        }
        return true;
    }

    public final void J() {
        if (this.j.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        pi0 pi0Var = (pi0) this.g.get();
        int iAddAndGet2 = 1;
        while (pi0Var == null) {
            iAddAndGet2 = this.j.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                pi0Var = (pi0) this.g.get();
            }
        }
        if (this.l) {
            iv3 iv3Var = this.b;
            boolean z = this.d;
            while (!this.h) {
                boolean z2 = this.e;
                if (!z && z2 && this.f != null) {
                    iv3Var.clear();
                    this.g.lazySet(null);
                    pi0Var.a(this.f);
                    return;
                }
                pi0Var.a((Object) null);
                if (z2) {
                    this.g.lazySet(null);
                    Throwable th = this.f;
                    if (th != null) {
                        pi0Var.a(th);
                        return;
                    } else {
                        pi0Var.a();
                        return;
                    }
                }
                iAddAndGet = this.j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.g.lazySet(null);
            return;
        }
        iv3 iv3Var2 = this.b;
        boolean z3 = !this.d;
        int iAddAndGet3 = 1;
        while (true) {
            long j = this.k.get();
            long j2 = 0;
            while (j != j2) {
                boolean z4 = this.e;
                Object objPoll = iv3Var2.poll();
                boolean z5 = objPoll == null;
                if (I(z3, z4, z5, pi0Var, iv3Var2)) {
                    return;
                }
                if (z5) {
                    break;
                }
                pi0Var.a(objPoll);
                j2++;
            }
            if (j == j2 && I(z3, this.e, iv3Var2.isEmpty(), pi0Var, iv3Var2)) {
                return;
            }
            if (j2 != 0 && j != LongCompanionObject.MAX_VALUE) {
                this.k.addAndGet(-j2);
            }
            iAddAndGet3 = this.j.addAndGet(-iAddAndGet3);
            if (iAddAndGet3 == 0) {
                return;
            } else {
                z3 = z3;
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (obj == null) {
            throw z14.a("onNext called with a null value.");
        }
        er3 er3Var = z14.a;
        if (this.e || this.h) {
            return;
        }
        this.b.offer(obj);
        J();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (this.e || this.h) {
            at0Var.b();
        } else {
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (th != null) {
            er3 er3Var = z14.a;
            if (!this.e && !this.h) {
                this.f = th;
                this.e = true;
                Runnable runnable = (Runnable) this.c.getAndSet(null);
                if (runnable != null) {
                    runnable.run();
                }
                J();
                return;
            }
            ud0.g(th);
            return;
        }
        throw z14.a("onError called with a null Throwable.");
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.e || this.h) {
            return;
        }
        this.e = true;
        Runnable runnable = (Runnable) this.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        J();
    }
}
