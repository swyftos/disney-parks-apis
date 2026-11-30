package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m15 extends AtomicInteger implements ku3, at0 {
    public static final lr4 k;
    public final ku3 a;
    public final pq2 b;
    public final int c;
    public volatile boolean d;
    public volatile boolean f;
    public at0 g;
    public volatile long j;
    public final AtomicReference h = new AtomicReference();
    public final AtomicLong i = new AtomicLong();
    public final gu3 e = new gu3();

    static {
        lr4 lr4Var = new lr4(null, -1L, 1);
        k = lr4Var;
        xc1.a(lr4Var);
    }

    public m15(ku3 ku3Var, pq2 pq2Var, int i) {
        this.a = ku3Var;
        this.b = pq2Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        lr4 lr4Var;
        if (this.d) {
            return;
        }
        long j = this.j + 1;
        this.j = j;
        lr4 lr4Var2 = (lr4) this.h.get();
        if (lr4Var2 != null) {
            xc1.a(lr4Var2);
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The publisher returned is null");
            mx3 mx3Var = (mx3) objA;
            lr4 lr4Var3 = new lr4(this, j, this.c);
            do {
                lr4Var = (lr4) this.h.get();
                if (lr4Var == k) {
                    return;
                }
            } while (!a0.d1.a(this.h, lr4Var, lr4Var3));
            mx3Var.b(lr4Var3);
        } catch (Throwable th) {
            lc4.a(th);
            this.g.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.g.b();
        AtomicReference atomicReference = this.h;
        lr4 lr4Var = k;
        lr4 lr4Var2 = (lr4) atomicReference.getAndSet(lr4Var);
        if (lr4Var2 != lr4Var && lr4Var2 != null) {
            xc1.a(lr4Var2);
        }
        this.e.a();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x000e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117 A[SYNTHETIC] */
    public final void c() {
        long j;
        boolean z;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        int iAddAndGet = 1;
        while (!this.f) {
            if (this.d) {
                if (((Throwable) this.e.get()) != null) {
                    AtomicReference atomicReference = this.h;
                    lr4 lr4Var = k;
                    lr4 lr4Var2 = (lr4) atomicReference.getAndSet(lr4Var);
                    if (lr4Var2 != lr4Var && lr4Var2 != null) {
                        xc1.a(lr4Var2);
                    }
                    this.e.b(ku3Var);
                    return;
                }
                if (this.h.get() == null) {
                    ku3Var.a();
                    return;
                }
            }
            lr4 lr4Var3 = (lr4) this.h.get();
            t83 t83Var = lr4Var3 != null ? lr4Var3.d : null;
            if (t83Var != null) {
                long j2 = this.i.get();
                long j3 = 0;
                while (true) {
                    if (j3 == j2) {
                        j = 0;
                    } else {
                        if (this.f) {
                            return;
                        }
                        boolean z2 = lr4Var3.e;
                        try {
                            objPoll = t83Var.poll();
                            j = 0;
                        } catch (Throwable th) {
                            lc4.a(th);
                            xc1.a(lr4Var3);
                            j = 0;
                            this.e.e(th);
                            z2 = true;
                            objPoll = null;
                        }
                        boolean z3 = objPoll == null;
                        if (lr4Var3 == this.h.get()) {
                            if (z2) {
                                if (((Throwable) this.e.get()) != null) {
                                    this.e.b(ku3Var);
                                    return;
                                } else if (z3) {
                                    a0.d1.a(this.h, lr4Var3, (Object) null);
                                }
                            }
                            if (!z3) {
                                ku3Var.a(objPoll);
                                j3++;
                            }
                        }
                        z = true;
                        if (j3 != j2 && lr4Var3.e) {
                            if (((Throwable) this.e.get()) != null) {
                                AtomicReference atomicReference2 = this.h;
                                lr4 lr4Var4 = k;
                                lr4 lr4Var5 = (lr4) atomicReference2.getAndSet(lr4Var4);
                                if (lr4Var5 != lr4Var4 && lr4Var5 != null) {
                                    xc1.a(lr4Var5);
                                }
                                this.e.b(ku3Var);
                                return;
                            }
                            if (t83Var.isEmpty()) {
                                a0.d1.a(this.h, lr4Var3, (Object) null);
                            }
                        }
                        if (j3 != j && !this.f) {
                            if (j2 != LongCompanionObject.MAX_VALUE) {
                                this.i.addAndGet(-j3);
                            }
                            if (lr4Var3.f != 1) {
                                ((at0) lr4Var3.get()).a(j3);
                            }
                        }
                        if (z) {
                            continue;
                        }
                    }
                    z = false;
                    if (j3 != j2) {
                    }
                    if (j3 != j) {
                        if (j2 != LongCompanionObject.MAX_VALUE) {
                            this.i.addAndGet(-j3);
                        }
                        if (lr4Var3.f != 1) {
                            ((at0) lr4Var3.get()).a(j3);
                        }
                    }
                    if (z) {
                        continue;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.g, at0Var)) {
            this.g = at0Var;
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (!this.d) {
            gu3 gu3Var = this.e;
            gu3Var.getClass();
            if (z14.d(gu3Var, th)) {
                AtomicReference atomicReference = this.h;
                lr4 lr4Var = k;
                lr4 lr4Var2 = (lr4) atomicReference.getAndSet(lr4Var);
                if (lr4Var2 != lr4Var && lr4Var2 != null) {
                    xc1.a(lr4Var2);
                }
                this.d = true;
                c();
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.i, j);
            if (this.j == 0) {
                this.g.a(LongCompanionObject.MAX_VALUE);
            } else {
                c();
            }
        }
    }
}
