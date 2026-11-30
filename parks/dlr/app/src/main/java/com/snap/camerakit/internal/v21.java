package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class v21 extends AtomicInteger implements at0 {
    public at0 a;
    public long b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong d = new AtomicLong();
    public final AtomicLong e = new AtomicLong();
    public volatile boolean f;
    public boolean g;

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (!xc1.b(j) || this.g) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            vl3.b(this.d, j);
            if (getAndIncrement() != 0) {
                return;
            }
            f();
            return;
        }
        long j2 = this.b;
        if (j2 != LongCompanionObject.MAX_VALUE) {
            long jA = vl3.a(j2, j);
            this.b = jA;
            if (jA == LongCompanionObject.MAX_VALUE) {
                this.g = true;
            }
        }
        at0 at0Var = this.a;
        if (decrementAndGet() != 0) {
            f();
        }
        if (at0Var != null) {
            at0Var.a(j);
        }
    }

    public void b() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (getAndIncrement() != 0) {
            return;
        }
        f();
    }

    public final void c(long j) {
        if (this.g) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            vl3.b(this.e, j);
            if (getAndIncrement() != 0) {
                return;
            }
            f();
            return;
        }
        long j2 = this.b;
        if (j2 != LongCompanionObject.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                ud0.g(new x31(jx.a("More produced than requested: ", j3)));
                j3 = 0;
            }
            this.b = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        f();
    }

    public void d(at0 at0Var) {
        e(at0Var);
    }

    public final void e(at0 at0Var) {
        if (this.f) {
            at0Var.b();
            return;
        }
        Objects.requireNonNull(at0Var, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            if (getAndIncrement() != 0) {
                return;
            }
            f();
            return;
        }
        this.a = at0Var;
        long j = this.b;
        if (decrementAndGet() != 0) {
            f();
        }
        if (j != 0) {
            at0Var.a(j);
        }
    }

    public final void f() {
        int iAddAndGet = 1;
        long jA = 0;
        at0 at0Var = null;
        do {
            at0 at0Var2 = (at0) this.c.get();
            if (at0Var2 != null) {
                at0Var2 = (at0) this.c.getAndSet(null);
            }
            long andSet = this.d.get();
            if (andSet != 0) {
                andSet = this.d.getAndSet(0L);
            }
            long andSet2 = this.e.get();
            if (andSet2 != 0) {
                andSet2 = this.e.getAndSet(0L);
            }
            at0 at0Var3 = this.a;
            if (this.f) {
                if (at0Var3 != null) {
                    at0Var3.b();
                    this.a = null;
                }
                if (at0Var2 != null) {
                    at0Var2.b();
                }
            } else {
                long jA2 = this.b;
                if (jA2 != LongCompanionObject.MAX_VALUE) {
                    jA2 = vl3.a(jA2, andSet);
                    if (jA2 != LongCompanionObject.MAX_VALUE) {
                        jA2 -= andSet2;
                        if (jA2 < 0) {
                            ud0.g(new x31(jx.a("More produced than requested: ", jA2)));
                            jA2 = 0;
                        }
                    }
                    this.b = jA2;
                }
                if (at0Var2 != null) {
                    this.a = at0Var2;
                    if (jA2 != 0) {
                        jA = vl3.a(jA, jA2);
                        at0Var = at0Var2;
                    }
                } else if (at0Var3 != null && andSet != 0) {
                    jA = vl3.a(jA, andSet);
                    at0Var = at0Var3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jA != 0) {
            at0Var.a(jA);
        }
    }
}
