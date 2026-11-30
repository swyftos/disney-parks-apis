package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wa extends AtomicInteger implements ku3, at0 {
    public final ku3 a;
    public final int b;
    public final pq2 g;
    public at0 i;
    public volatile boolean j;
    public final AtomicLong c = new AtomicLong();
    public final nj1 d = new nj1();
    public final gu3 f = new gu3();
    public final AtomicInteger e = new AtomicInteger(1);
    public final AtomicReference h = new AtomicReference();

    public wa(ku3 ku3Var, pq2 pq2Var, int i) {
        this.a = ku3Var;
        this.g = pq2Var;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        try {
            Object objA = this.g.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null MaybeSource");
            at2 at2Var = (at2) objA;
            this.e.getAndIncrement();
            e1 e1Var = new e1(this);
            if (this.j || !this.d.a(e1Var)) {
                return;
            }
            ((wj0) at2Var).i(e1Var);
        } catch (Throwable th) {
            lc4.a(th);
            this.i.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.j = true;
        this.i.b();
        this.d.c();
        this.f.a();
    }

    public final void c() {
        ku3 ku3Var = this.a;
        AtomicInteger atomicInteger = this.e;
        AtomicReference atomicReference = this.h;
        int iAddAndGet = 1;
        do {
            long j = this.c.get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    break;
                }
                if (this.j) {
                    iv3 iv3Var = (iv3) this.h.get();
                    if (iv3Var != null) {
                        iv3Var.clear();
                        return;
                    }
                    return;
                }
                if (((Throwable) this.f.get()) != null) {
                    iv3 iv3Var2 = (iv3) this.h.get();
                    if (iv3Var2 != null) {
                        iv3Var2.clear();
                    }
                    this.f.b(ku3Var);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                iv3 iv3Var3 = (iv3) atomicReference.get();
                Object objPoll = iv3Var3 != null ? iv3Var3.poll() : null;
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.f.b(ku3Var);
                    return;
                } else {
                    if (z2) {
                        break;
                    }
                    ku3Var.a(objPoll);
                    j2++;
                }
            }
            if (j2 == j) {
                if (this.j) {
                    iv3 iv3Var4 = (iv3) this.h.get();
                    if (iv3Var4 != null) {
                        iv3Var4.clear();
                        return;
                    }
                    return;
                }
                if (((Throwable) this.f.get()) != null) {
                    iv3 iv3Var5 = (iv3) this.h.get();
                    if (iv3Var5 != null) {
                        iv3Var5.clear();
                    }
                    this.f.b(ku3Var);
                    return;
                }
                boolean z3 = atomicInteger.get() == 0;
                iv3 iv3Var6 = (iv3) atomicReference.get();
                boolean z4 = iv3Var6 == null || iv3Var6.isEmpty();
                if (z3 && z4) {
                    this.f.b(ku3Var);
                    return;
                }
            }
            if (j2 != 0) {
                vl3.d(this.c, j2);
                if (this.b != Integer.MAX_VALUE) {
                    this.i.a(j2);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.i, at0Var)) {
            this.i = at0Var;
            this.a.d(this);
            int i = this.b;
            if (i == Integer.MAX_VALUE) {
                at0Var.a(LongCompanionObject.MAX_VALUE);
            } else {
                at0Var.a(i);
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.e.decrementAndGet();
        if (this.f.e(th)) {
            this.d.c();
            if (getAndIncrement() == 0) {
                c();
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.e.decrementAndGet();
        if (getAndIncrement() == 0) {
            c();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.c, j);
            if (getAndIncrement() == 0) {
                c();
            }
        }
    }
}
