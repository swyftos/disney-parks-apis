package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ea extends AtomicInteger implements gc0, qo2 {
    public final Object a;
    public final iv3 b;
    public final t36 c;
    public volatile boolean d;
    public Throwable e;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicReference g = new AtomicReference();
    public final AtomicInteger h = new AtomicInteger();

    public ea(int i, t36 t36Var, Object obj) {
        this.b = new iv3(i);
        this.c = t36Var;
        this.a = obj;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        iv3 iv3Var = this.b;
        ik3 ik3Var = (ik3) this.g.get();
        int iAddAndGet = 1;
        while (true) {
            if (ik3Var != null) {
                while (true) {
                    boolean z = this.d;
                    Object objPoll = iv3Var.poll();
                    boolean z2 = objPoll == null;
                    if (this.f.get()) {
                        this.b.clear();
                        this.g.lazySet(null);
                        if ((this.h.get() & 2) == 0) {
                            t36 t36Var = this.c;
                            Object obj = this.a;
                            t36Var.getClass();
                            if (obj == null) {
                                obj = t36.h;
                            }
                            t36Var.e.remove(obj);
                            if (t36Var.decrementAndGet() == 0) {
                                t36Var.f.c();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (z) {
                        Throwable th = this.e;
                        if (th != null) {
                            this.b.clear();
                            this.g.lazySet(null);
                            ik3Var.a(th);
                            return;
                        } else if (z2) {
                            this.g.lazySet(null);
                            ik3Var.a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    } else {
                        ik3Var.a(objPoll);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (ik3Var == null) {
                ik3Var = (ik3) this.g.get();
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.f.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.g.lazySet(null);
            if ((this.h.get() & 2) == 0) {
                t36 t36Var = this.c;
                Object obj = this.a;
                t36Var.getClass();
                if (obj == null) {
                    obj = t36.h;
                }
                t36Var.e.remove(obj);
                if (t36Var.decrementAndGet() == 0) {
                    t36Var.f.c();
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        int i;
        do {
            i = this.h.get();
            if ((i & 1) != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("Only one Observer allowed!");
                ik3Var.c(m16.INSTANCE);
                ik3Var.a((Throwable) illegalStateException);
                return;
            }
        } while (!this.h.compareAndSet(i, i | 1));
        ik3Var.c(this);
        this.g.lazySet(ik3Var);
        if (this.f.get()) {
            this.g.lazySet(null);
        } else {
            a();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f.get();
    }
}
