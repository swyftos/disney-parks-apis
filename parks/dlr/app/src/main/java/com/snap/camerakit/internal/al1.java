package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class al1 extends ae2 implements ku3 {
    public static final uu1[] l = new uu1[0];
    public static final uu1[] m = new uu1[0];
    public final int d;
    public final int e;
    public volatile t83 g;
    public int h;
    public volatile boolean i;
    public Throwable j;
    public int k;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference f = new AtomicReference();
    public final AtomicReference c = new AtomicReference(l);

    public al1(int i) {
        this.d = i;
        this.e = i - (i >> 2);
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        uu1[] uu1VarArr;
        uu1[] uu1VarArr2;
        uu1 uu1Var = new uu1(ku3Var, this);
        ku3Var.d(uu1Var);
        do {
            uu1VarArr = (uu1[]) this.c.get();
            if (uu1VarArr == m) {
                Throwable th = this.j;
                if (th != null) {
                    ku3Var.a(th);
                    return;
                } else {
                    ku3Var.a();
                    return;
                }
            }
            int length = uu1VarArr.length;
            uu1VarArr2 = new uu1[length + 1];
            System.arraycopy(uu1VarArr, 0, uu1VarArr2, 0, length);
            uu1VarArr2[length] = uu1Var;
        } while (!a0.d1.a(this.c, uu1VarArr, uu1VarArr2));
        if (uu1Var.get() == Long.MIN_VALUE) {
            I(uu1Var);
        } else {
            J();
        }
    }

    public final void I(uu1 uu1Var) {
        uu1[] uu1VarArr;
        uu1[] uu1VarArr2;
        do {
            uu1VarArr = (uu1[]) this.c.get();
            int length = uu1VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (uu1VarArr[i] == uu1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                uu1VarArr2 = l;
            } else {
                uu1[] uu1VarArr3 = new uu1[length - 1];
                System.arraycopy(uu1VarArr, 0, uu1VarArr3, 0, i);
                System.arraycopy(uu1VarArr, i + 1, uu1VarArr3, i, (length - i) - 1);
                uu1VarArr2 = uu1VarArr3;
            }
        } while (!a0.d1.a(this.c, uu1VarArr, uu1VarArr2));
    }

    public final void J() {
        AtomicReference atomicReference;
        Throwable th;
        Throwable th2;
        if (this.b.getAndIncrement() != 0) {
            return;
        }
        t83 t83Var = this.g;
        int i = this.k;
        int i2 = this.e;
        boolean z = this.h != 1;
        AtomicReference atomicReference2 = this.c;
        uu1[] uu1VarArr = (uu1[]) atomicReference2.get();
        int iAddAndGet = 1;
        while (true) {
            int length = uu1VarArr.length;
            if (t83Var == null || length == 0) {
                atomicReference = atomicReference2;
            } else {
                int length2 = uu1VarArr.length;
                long j = LongCompanionObject.MAX_VALUE;
                long j2 = Long.MAX_VALUE;
                int i3 = 0;
                while (i3 < length2) {
                    uu1 uu1Var = uu1VarArr[i3];
                    AtomicReference atomicReference3 = atomicReference2;
                    long j3 = uu1Var.get() - uu1Var.c;
                    if (j3 == Long.MIN_VALUE) {
                        length--;
                    } else if (j2 > j3) {
                        j2 = j3;
                    }
                    i3++;
                    atomicReference2 = atomicReference3;
                }
                atomicReference = atomicReference2;
                long j4 = 0;
                if (length == 0) {
                    j2 = 0;
                }
                while (true) {
                    if (j2 != j4) {
                        if (this.f.get() == xc1.CANCELLED) {
                            t83Var.clear();
                            return;
                        }
                        boolean z2 = this.i;
                        if (z2 && (th2 = this.j) != null) {
                            K(th2);
                            return;
                        }
                        try {
                            Object objPoll = t83Var.poll();
                            boolean z3 = objPoll == null;
                            if (z2 && z3) {
                                Throwable th3 = this.j;
                                if (th3 != null) {
                                    K(th3);
                                    return;
                                }
                                for (uu1 uu1Var2 : (uu1[]) this.c.getAndSet(m)) {
                                    if (uu1Var2.get() != Long.MIN_VALUE) {
                                        uu1Var2.a.a();
                                    }
                                }
                                return;
                            }
                            if (!z3) {
                                int length3 = uu1VarArr.length;
                                int i4 = 0;
                                boolean z4 = false;
                                while (i4 < length3) {
                                    uu1 uu1Var3 = uu1VarArr[i4];
                                    long j5 = uu1Var3.get();
                                    if (j5 != Long.MIN_VALUE) {
                                        if (j5 != j) {
                                            uu1Var3.c++;
                                        }
                                        uu1Var3.a.a(objPoll);
                                    } else {
                                        z4 = true;
                                    }
                                    i4++;
                                    j = LongCompanionObject.MAX_VALUE;
                                }
                                j2--;
                                if (z && (i = i + 1) == i2) {
                                    ((at0) this.f.get()).a(i2);
                                    i = 0;
                                }
                                uu1[] uu1VarArr2 = (uu1[]) atomicReference.get();
                                if (z4 || uu1VarArr2 != uu1VarArr) {
                                    uu1VarArr = uu1VarArr2;
                                } else {
                                    j4 = 0;
                                    j = LongCompanionObject.MAX_VALUE;
                                }
                            }
                            atomicReference2 = atomicReference;
                        } catch (Throwable th4) {
                            lc4.a(th4);
                            xc1.a(this.f);
                            K(th4);
                            return;
                        }
                    }
                    if (j2 == j4) {
                        if (this.f.get() == xc1.CANCELLED) {
                            t83Var.clear();
                            return;
                        }
                        boolean z5 = this.i;
                        if (z5 && (th = this.j) != null) {
                            K(th);
                            return;
                        }
                        if (z5 && t83Var.isEmpty()) {
                            Throwable th5 = this.j;
                            if (th5 != null) {
                                K(th5);
                                return;
                            }
                            for (uu1 uu1Var4 : (uu1[]) this.c.getAndSet(m)) {
                                if (uu1Var4.get() != Long.MIN_VALUE) {
                                    uu1Var4.a.a();
                                }
                            }
                            return;
                        }
                    }
                }
            }
            this.k = i;
            iAddAndGet = this.b.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (t83Var == null) {
                t83Var = this.g;
            }
            uu1VarArr = (uu1[]) atomicReference.get();
            atomicReference2 = atomicReference;
        }
    }

    public final void K(Throwable th) {
        for (uu1 uu1Var : (uu1[]) this.c.getAndSet(m)) {
            if (uu1Var.get() != Long.MIN_VALUE) {
                uu1Var.a.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.i) {
            return;
        }
        if (this.h != 0 || this.g.offer(obj)) {
            J();
        } else {
            ((at0) this.f.get()).b();
            a((Throwable) new i16());
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.f, at0Var)) {
            boolean z = at0Var instanceof so1;
            long j = LongCompanionObject.MAX_VALUE;
            if (z) {
                so1 so1Var = (so1) at0Var;
                int iA = so1Var.a(3);
                if (iA == 1) {
                    this.h = iA;
                    this.g = so1Var;
                    this.i = true;
                    J();
                    return;
                }
                if (iA == 2) {
                    this.h = iA;
                    this.g = so1Var;
                    int i = this.d;
                    if (i >= 0) {
                        j = i;
                    }
                    at0Var.a(j);
                    return;
                }
            }
            int i2 = this.d;
            this.g = i2 < 0 ? new iv3(-i2) : new nl3(i2);
            int i3 = this.d;
            if (i3 >= 0) {
                j = i3;
            }
            at0Var.a(j);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.i) {
            ud0.g(th);
            return;
        }
        this.j = th;
        this.i = true;
        J();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        J();
    }
}
