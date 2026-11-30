package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mu5 extends AtomicInteger implements ku3, at0 {
    public static final ok5[] q = new ok5[0];
    public static final ok5[] r = new ok5[0];
    public final ku3 a;
    public final pq2 b;
    public final int c;
    public final int d;
    public volatile zy2 e;
    public volatile boolean f;
    public final gu3 g = new gu3();
    public volatile boolean h;
    public final AtomicReference i;
    public final AtomicLong j;
    public at0 k;
    public long l;
    public long m;
    public int n;
    public int o;
    public final int p;

    public mu5(ku3 ku3Var, pq2 pq2Var, int i, int i2) {
        AtomicReference atomicReference = new AtomicReference();
        this.i = atomicReference;
        this.j = new AtomicLong();
        this.a = ku3Var;
        this.b = pq2Var;
        this.c = i;
        this.d = i2;
        this.p = Math.max(1, i >> 1);
        atomicReference.lazySet(q);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        ok5[] ok5VarArr;
        ok5[] ok5VarArr2;
        if (this.f) {
            return;
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null Publisher");
            mx3 mx3Var = (mx3) objA;
            if (!(mx3Var instanceof f72)) {
                int i = this.d;
                long j = this.l;
                this.l = 1 + j;
                ok5 ok5Var = new ok5(this, i, j);
                do {
                    ok5VarArr = (ok5[]) this.i.get();
                    if (ok5VarArr == r) {
                        xc1.a(ok5Var);
                        return;
                    }
                    int length = ok5VarArr.length;
                    ok5VarArr2 = new ok5[length + 1];
                    System.arraycopy(ok5VarArr, 0, ok5VarArr2, 0, length);
                    ok5VarArr2[length] = ok5Var;
                } while (!a0.d1.a(this.i, ok5VarArr, ok5VarArr2));
                mx3Var.b(ok5Var);
                return;
            }
            try {
                Object obj2 = ((f72) mx3Var).get();
                if (obj2 == null) {
                    if (this.c == Integer.MAX_VALUE || this.h) {
                        return;
                    }
                    int i2 = this.o + 1;
                    this.o = i2;
                    int i3 = this.p;
                    if (i2 == i3) {
                        this.o = 0;
                        this.k.a(i3);
                        return;
                    }
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    long j2 = this.j.get();
                    zy2 iv3Var = this.e;
                    if (j2 == 0 || !(iv3Var == null || iv3Var.isEmpty())) {
                        if (iv3Var == null && (iv3Var = this.e) == null) {
                            iv3Var = this.c == Integer.MAX_VALUE ? new iv3(this.d) : new nl3(this.c);
                            this.e = iv3Var;
                        }
                        if (!iv3Var.offer(obj2)) {
                            a((Throwable) new i16("Scalar queue full?!"));
                        }
                    } else {
                        this.a.a(obj2);
                        if (j2 != LongCompanionObject.MAX_VALUE) {
                            this.j.decrementAndGet();
                        }
                        if (this.c != Integer.MAX_VALUE && !this.h) {
                            int i4 = this.o + 1;
                            this.o = i4;
                            int i5 = this.p;
                            if (i4 == i5) {
                                this.o = 0;
                                this.k.a(i5);
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    zy2 iv3Var2 = this.e;
                    if (iv3Var2 == null) {
                        iv3Var2 = this.c == Integer.MAX_VALUE ? new iv3(this.d) : new nl3(this.c);
                        this.e = iv3Var2;
                    }
                    if (!iv3Var2.offer(obj2)) {
                        a((Throwable) new i16("Scalar queue full?!"));
                        return;
                    } else if (getAndIncrement() != 0) {
                        return;
                    }
                }
                f();
            } catch (Throwable th) {
                lc4.a(th);
                this.g.e(th);
                e();
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.k.b();
            a(th2);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        zy2 zy2Var;
        if (this.h) {
            return;
        }
        this.h = true;
        this.k.b();
        AtomicReference atomicReference = this.i;
        ok5[] ok5VarArr = r;
        ok5[] ok5VarArr2 = (ok5[]) atomicReference.getAndSet(ok5VarArr);
        if (ok5VarArr2 != ok5VarArr) {
            for (ok5 ok5Var : ok5VarArr2) {
                ok5Var.getClass();
                xc1.a(ok5Var);
            }
            this.g.a();
        }
        if (getAndIncrement() != 0 || (zy2Var = this.e) == null) {
            return;
        }
        zy2Var.clear();
    }

    public final boolean c() {
        if (this.h) {
            zy2 zy2Var = this.e;
            if (zy2Var != null) {
                zy2Var.clear();
            }
            return true;
        }
        if (this.g.get() == null) {
            return false;
        }
        zy2 zy2Var2 = this.e;
        if (zy2Var2 != null) {
            zy2Var2.clear();
        }
        this.g.b(this.a);
        return true;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.k, at0Var)) {
            this.k = at0Var;
            this.a.d(this);
            if (this.h) {
                return;
            }
            int i = this.c;
            if (i == Integer.MAX_VALUE) {
                at0Var.a(LongCompanionObject.MAX_VALUE);
            } else {
                at0Var.a(i);
            }
        }
    }

    public final void e() {
        if (getAndIncrement() == 0) {
            f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x017b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0188  */
    /* JADX WARN: Code duplicated, block: B:111:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x010f A[EDGE_INSN: B:154:0x010f->B:78:0x010f BREAK  A[LOOP:4: B:64:0x00cf->B:72:0x00e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2 A[LOOP:4: B:64:0x00cf->B:72:0x00e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0115  */
    /* JADX WARN: Code duplicated, block: B:82:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149  */
    /* JADX WARN: Code duplicated, block: B:91:0x0151  */
    public final void f() {
        long j;
        int i;
        long j2;
        boolean z;
        long j3;
        long j4;
        int i2;
        int i3;
        boolean z2;
        ok5 ok5Var;
        Object objPoll;
        t83 t83Var;
        boolean z3;
        long j5;
        long jAddAndGet;
        long j6;
        long j7;
        long j8;
        ku3 ku3Var = this.a;
        int iAddAndGet = 1;
        while (!c()) {
            zy2 zy2Var = this.e;
            long jAddAndGet2 = this.j.get();
            boolean z4 = jAddAndGet2 == LongCompanionObject.MAX_VALUE;
            if (zy2Var != null) {
                long j9 = 0;
                j = 0;
                while (jAddAndGet2 != 0) {
                    Object objPoll2 = zy2Var.poll();
                    if (c()) {
                        return;
                    }
                    if (objPoll2 == null) {
                        break;
                    }
                    ku3Var.a(objPoll2);
                    j++;
                    j9++;
                    jAddAndGet2--;
                }
                if (j9 != 0) {
                    jAddAndGet2 = z4 ? LongCompanionObject.MAX_VALUE : this.j.addAndGet(-j9);
                }
            } else {
                j = 0;
            }
            boolean z5 = this.f;
            zy2 zy2Var2 = this.e;
            ok5[] ok5VarArr = (ok5[]) this.i.get();
            int length = ok5VarArr.length;
            if (z5 && ((zy2Var2 == null || zy2Var2.isEmpty()) && length == 0)) {
                this.g.b(this.a);
                return;
            }
            if (length != 0) {
                long j10 = this.m;
                int i4 = this.n;
                if (length > i4) {
                    j3 = 0;
                    if (ok5VarArr[i4].a != j10) {
                    }
                    j4 = jAddAndGet2;
                    i2 = 0;
                    i3 = i4;
                    z2 = false;
                    while (true) {
                        if (i2 < length) {
                            i = iAddAndGet;
                            ok5VarArr = ok5VarArr;
                            ku3Var = ku3Var;
                            z = z2;
                            break;
                        }
                        if (c()) {
                            return;
                        }
                        ok5Var = ok5VarArr[i3];
                        objPoll = null;
                        while (true) {
                            t83Var = ok5Var.f;
                            i = iAddAndGet;
                            if (t83Var != null) {
                                ok5VarArr = ok5VarArr;
                                ku3Var = ku3Var;
                                break;
                            }
                            j5 = j3;
                            while (j4 != j3) {
                                if (c()) {
                                    return;
                                }
                                try {
                                    objPoll = t83Var.poll();
                                    if (objPoll == null) {
                                        break;
                                    }
                                    ku3Var.a(objPoll);
                                    j4--;
                                    j5++;
                                } catch (Throwable th) {
                                    lc4.a(th);
                                    xc1.a(ok5Var);
                                    this.g.e(th);
                                    this.k.b();
                                    if (c()) {
                                        return;
                                    }
                                    b(ok5Var);
                                    i2++;
                                    ok5VarArr = ok5VarArr;
                                    z2 = true;
                                    ku3Var = ku3Var;
                                }
                            }
                            if (j5 != j3) {
                                if (z4) {
                                    jAddAndGet = LongCompanionObject.MAX_VALUE;
                                } else {
                                    jAddAndGet = this.j.addAndGet(-j5);
                                }
                                if (ok5Var.h != 1) {
                                    ku3Var = ku3Var;
                                    j8 = ok5Var.g + j5;
                                    j6 = jAddAndGet;
                                    if (j8 >= ok5Var.c) {
                                        j7 = j3;
                                        ok5Var.g = j7;
                                        ((at0) ok5Var.get()).a(j8);
                                    } else {
                                        j7 = j3;
                                        ok5Var.g = j8;
                                    }
                                } else {
                                    ku3Var = ku3Var;
                                    j6 = jAddAndGet;
                                    j7 = j3;
                                }
                                j3 = j7;
                                j4 = j6;
                            } else {
                                ok5VarArr = ok5VarArr;
                                ku3Var = ku3Var;
                            }
                            if (j4 == j3 || objPoll == null) {
                                break;
                            }
                            ku3Var = ku3Var;
                            ok5VarArr = ok5VarArr;
                            iAddAndGet = i;
                            j3 = 0;
                        }
                        z3 = ok5Var.e;
                        t83 t83Var2 = ok5Var.f;
                        if (z3 && (t83Var2 == null || t83Var2.isEmpty())) {
                            b(ok5Var);
                            if (c()) {
                                return;
                            }
                            j++;
                            z2 = true;
                        }
                        if (j4 == 0) {
                            z = z2;
                            break;
                        }
                        i3++;
                        if (i3 == length) {
                            i3 = 0;
                        }
                        i2++;
                        ku3Var = ku3Var;
                        ok5VarArr = ok5VarArr;
                        iAddAndGet = i;
                        j3 = 0;
                    }
                    this.n = i3;
                    this.m = ok5VarArr[i3].a;
                    j2 = 0;
                } else {
                    j3 = 0;
                }
                if (length <= i4) {
                    i4 = 0;
                }
                for (int i5 = 0; i5 < length && ok5VarArr[i4].a != j10; i5++) {
                    i4++;
                    if (i4 == length) {
                        i4 = 0;
                    }
                }
                this.n = i4;
                this.m = ok5VarArr[i4].a;
                j4 = jAddAndGet2;
                i2 = 0;
                i3 = i4;
                z2 = false;
                while (true) {
                    if (i2 < length) {
                        i = iAddAndGet;
                        ok5VarArr = ok5VarArr;
                        ku3Var = ku3Var;
                        z = z2;
                        break;
                    }
                    if (c()) {
                        return;
                    }
                    ok5Var = ok5VarArr[i3];
                    objPoll = null;
                    while (true) {
                        t83Var = ok5Var.f;
                        i = iAddAndGet;
                        if (t83Var != null) {
                            j5 = j3;
                            while (j4 != j3) {
                                if (c()) {
                                    return;
                                }
                                objPoll = t83Var.poll();
                                if (objPoll == null) {
                                    break;
                                    break;
                                } else {
                                    ku3Var.a(objPoll);
                                    j4--;
                                    j5++;
                                }
                            }
                            if (j5 != j3) {
                                if (z4) {
                                    jAddAndGet = this.j.addAndGet(-j5);
                                } else {
                                    jAddAndGet = LongCompanionObject.MAX_VALUE;
                                }
                                if (ok5Var.h != 1) {
                                    ku3Var = ku3Var;
                                    j8 = ok5Var.g + j5;
                                    j6 = jAddAndGet;
                                    if (j8 >= ok5Var.c) {
                                        j7 = j3;
                                        ok5Var.g = j7;
                                        ((at0) ok5Var.get()).a(j8);
                                    } else {
                                        j7 = j3;
                                        ok5Var.g = j8;
                                    }
                                } else {
                                    ku3Var = ku3Var;
                                    j6 = jAddAndGet;
                                    j7 = j3;
                                }
                                j3 = j7;
                                j4 = j6;
                            } else {
                                ok5VarArr = ok5VarArr;
                                ku3Var = ku3Var;
                            }
                            if (j4 == j3) {
                                break;
                            }
                            break;
                            break;
                        }
                        ok5VarArr = ok5VarArr;
                        ku3Var = ku3Var;
                        break;
                        ku3Var = ku3Var;
                        ok5VarArr = ok5VarArr;
                        iAddAndGet = i;
                        j3 = 0;
                    }
                    z3 = ok5Var.e;
                    t83 t83Var3 = ok5Var.f;
                    if (z3) {
                        b(ok5Var);
                        if (c()) {
                            return;
                        }
                        j++;
                        z2 = true;
                    }
                    if (j4 == 0) {
                        z = z2;
                        break;
                    }
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                    i2++;
                    ku3Var = ku3Var;
                    ok5VarArr = ok5VarArr;
                    iAddAndGet = i;
                    j3 = 0;
                }
                this.n = i3;
                this.m = ok5VarArr[i3].a;
                j2 = 0;
            } else {
                ku3Var = ku3Var;
                i = iAddAndGet;
                j2 = 0;
                z = false;
            }
            long j11 = j;
            if (j11 != j2 && !this.h) {
                this.k.a(j11);
            }
            if (z) {
                iAddAndGet = i;
            } else {
                iAddAndGet = addAndGet(-i);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public final void b(ok5 ok5Var) {
        ok5[] ok5VarArr;
        ok5[] ok5VarArr2;
        do {
            ok5VarArr = (ok5[]) this.i.get();
            int length = ok5VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (ok5VarArr[i] == ok5Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                ok5VarArr2 = q;
            } else {
                ok5[] ok5VarArr3 = new ok5[length - 1];
                System.arraycopy(ok5VarArr, 0, ok5VarArr3, 0, i);
                System.arraycopy(ok5VarArr, i + 1, ok5VarArr3, i, (length - i) - 1);
                ok5VarArr2 = ok5VarArr3;
            }
        } while (!a0.d1.a(this.i, ok5VarArr, ok5VarArr2));
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.f) {
            ud0.g(th);
            return;
        }
        if (this.g.e(th)) {
            this.f = true;
            for (ok5 ok5Var : (ok5[]) this.i.getAndSet(r)) {
                ok5Var.getClass();
                xc1.a(ok5Var);
            }
            e();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        e();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.j, j);
            e();
        }
    }
}
