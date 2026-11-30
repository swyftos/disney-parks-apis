package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x53 extends ta1 {
    public static final cw2[] l = new cw2[0];
    public static final cw2[] m = new cw2[0];
    public final int e;
    public final int f;
    public volatile t83 g;
    public volatile boolean h;
    public volatile Throwable i;
    public int j;
    public int k;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference d = new AtomicReference(l);
    public final AtomicReference c = new AtomicReference();

    public x53(int i) {
        this.e = i;
        this.f = i - (i >> 2);
    }

    public static x53 J() {
        return new x53(ae2.a);
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        cw2[] cw2VarArr;
        Throwable th;
        cw2[] cw2VarArr2;
        cw2 cw2Var = new cw2(ku3Var, this);
        ku3Var.d(cw2Var);
        do {
            cw2VarArr = (cw2[]) this.d.get();
            if (cw2VarArr == m) {
                if (!this.h || (th = this.i) == null) {
                    ku3Var.a();
                    return;
                } else {
                    ku3Var.a(th);
                    return;
                }
            }
            int length = cw2VarArr.length;
            cw2VarArr2 = new cw2[length + 1];
            System.arraycopy(cw2VarArr, 0, cw2VarArr2, 0, length);
            cw2VarArr2[length] = cw2Var;
        } while (!a0.d1.a(this.d, cw2VarArr, cw2VarArr2));
        if (cw2Var.get() == Long.MIN_VALUE) {
            I(cw2Var);
        } else {
            K();
        }
    }

    public final void I(cw2 cw2Var) {
        while (true) {
            cw2[] cw2VarArr = (cw2[]) this.d.get();
            int length = cw2VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cw2VarArr[i] == cw2Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length != 1) {
                cw2[] cw2VarArr2 = new cw2[length - 1];
                System.arraycopy(cw2VarArr, 0, cw2VarArr2, 0, i);
                System.arraycopy(cw2VarArr, i + 1, cw2VarArr2, i, (length - i) - 1);
                if (a0.d1.a(this.d, cw2VarArr, cw2VarArr2)) {
                    return;
                }
            } else if (a0.d1.a(this.d, cw2VarArr, l)) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0016 A[SYNTHETIC] */
    public final void K() {
        int i;
        Object objPoll;
        if (this.b.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.d;
        int i2 = this.j;
        int i3 = this.f;
        int i4 = this.k;
        boolean z = true;
        int iAddAndGet = 1;
        while (true) {
            t83 t83Var = this.g;
            if (t83Var != null) {
                cw2[] cw2VarArr = (cw2[]) atomicReference.get();
                if (cw2VarArr.length != 0) {
                    int i5 = 0;
                    long jMin = -1;
                    for (cw2 cw2Var : cw2VarArr) {
                        long j = cw2Var.get();
                        if (j >= 0) {
                            jMin = jMin == -1 ? j - cw2Var.c : Math.min(jMin, j - cw2Var.c);
                        }
                    }
                    int i6 = i2;
                    while (true) {
                        if (jMin > 0) {
                            cw2[] cw2VarArr2 = (cw2[]) atomicReference.get();
                            if (cw2VarArr2 == m) {
                                t83Var.clear();
                                return;
                            }
                            if (cw2VarArr != cw2VarArr2) {
                                i = iAddAndGet;
                            } else {
                                boolean z2 = this.h;
                                try {
                                    objPoll = t83Var.poll();
                                } catch (Throwable th) {
                                    lc4.a(th);
                                    xc1.a(this.c);
                                    this.i = th;
                                    this.h = z;
                                    objPoll = null;
                                    z2 = z;
                                }
                                boolean z3 = objPoll == null ? z : false;
                                if (z2 && z3) {
                                    Throwable th2 = this.i;
                                    if (th2 != null) {
                                        cw2[] cw2VarArr3 = (cw2[]) atomicReference.getAndSet(m);
                                        int length = cw2VarArr3.length;
                                        while (i5 < length) {
                                            cw2 cw2Var2 = cw2VarArr3[i5];
                                            if (cw2Var2.get() != Long.MIN_VALUE) {
                                                cw2Var2.a.a(th2);
                                            }
                                            i5++;
                                        }
                                        return;
                                    }
                                    cw2[] cw2VarArr4 = (cw2[]) atomicReference.getAndSet(m);
                                    int length2 = cw2VarArr4.length;
                                    while (i5 < length2) {
                                        cw2 cw2Var3 = cw2VarArr4[i5];
                                        if (cw2Var3.get() != Long.MIN_VALUE) {
                                            cw2Var3.a.a();
                                        }
                                        i5++;
                                    }
                                    return;
                                }
                                if (!z3) {
                                    int length3 = cw2VarArr.length;
                                    int i7 = 0;
                                    while (i7 < length3) {
                                        cw2 cw2Var4 = cw2VarArr[i7];
                                        int i8 = iAddAndGet;
                                        if (cw2Var4.get() != Long.MIN_VALUE) {
                                            cw2Var4.c++;
                                            cw2Var4.a.a(objPoll);
                                        }
                                        i7++;
                                        iAddAndGet = i8;
                                    }
                                    int i9 = iAddAndGet;
                                    jMin--;
                                    z = true;
                                    if (i4 != 1 && (i6 = i6 + 1) == i3) {
                                        ((at0) this.c.get()).a(i3);
                                        i6 = 0;
                                    }
                                    iAddAndGet = i9;
                                }
                            }
                            i2 = i6;
                            iAddAndGet = i;
                        }
                        i = iAddAndGet;
                        if (jMin == 0) {
                            cw2[] cw2VarArr5 = (cw2[]) atomicReference.get();
                            cw2[] cw2VarArr6 = m;
                            if (cw2VarArr5 == cw2VarArr6) {
                                t83Var.clear();
                                return;
                            }
                            if (cw2VarArr != cw2VarArr5) {
                                i2 = i6;
                                iAddAndGet = i;
                            } else if (this.h && t83Var.isEmpty()) {
                                Throwable th3 = this.i;
                                if (th3 != null) {
                                    cw2[] cw2VarArr7 = (cw2[]) atomicReference.getAndSet(cw2VarArr6);
                                    int length4 = cw2VarArr7.length;
                                    while (i5 < length4) {
                                        cw2 cw2Var5 = cw2VarArr7[i5];
                                        if (cw2Var5.get() != Long.MIN_VALUE) {
                                            cw2Var5.a.a(th3);
                                        }
                                        i5++;
                                    }
                                    return;
                                }
                                cw2[] cw2VarArr8 = (cw2[]) atomicReference.getAndSet(cw2VarArr6);
                                int length5 = cw2VarArr8.length;
                                while (i5 < length5) {
                                    cw2 cw2Var6 = cw2VarArr8[i5];
                                    if (cw2Var6.get() != Long.MIN_VALUE) {
                                        cw2Var6.a.a();
                                    }
                                    i5++;
                                }
                                return;
                            }
                        }
                        i2 = i6;
                        this.j = i2;
                        iAddAndGet = this.b.addAndGet(-i);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
            }
            i = iAddAndGet;
            this.j = i2;
            iAddAndGet = this.b.addAndGet(-i);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public final void L() {
        if (xc1.a(this.c, bd0.INSTANCE)) {
            this.g = new nl3(this.e);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.h) {
            return;
        }
        if (this.k == 0) {
            if (obj == null) {
                throw z14.a("onNext called with a null value.");
            }
            er3 er3Var = z14.a;
            if (!this.g.offer(obj)) {
                xc1.a(this.c);
                a((Throwable) new i16());
                return;
            }
        }
        K();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            if (at0Var instanceof so1) {
                so1 so1Var = (so1) at0Var;
                int iA = so1Var.a(3);
                if (iA == 1) {
                    this.k = iA;
                    this.g = so1Var;
                    this.h = true;
                    K();
                    return;
                }
                if (iA == 2) {
                    this.k = iA;
                    this.g = so1Var;
                    at0Var.a(this.e);
                    return;
                }
            }
            this.g = new nl3(this.e);
            at0Var.a(this.e);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (th != null) {
            er3 er3Var = z14.a;
            if (!this.h) {
                this.i = th;
                this.h = true;
                K();
                return;
            }
            ud0.g(th);
            return;
        }
        throw z14.a("onError called with a null Throwable.");
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.h = true;
        K();
    }
}
