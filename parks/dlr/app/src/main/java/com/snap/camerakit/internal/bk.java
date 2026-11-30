package com.snap.camerakit.internal;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bk extends AtomicInteger implements gc0, ik3 {
    public static final x9[] o = new x9[0];
    public static final x9[] p = new x9[0];
    public final ik3 a;
    public final pq2 b;
    public final int c;
    public final int d;
    public volatile zy2 e;
    public volatile boolean f;
    public final gu3 g = new gu3();
    public volatile boolean h;
    public final AtomicReference i;
    public gc0 j;
    public long k;
    public int l;
    public final Queue m;
    public int n;

    public bk(ik3 ik3Var, pq2 pq2Var, int i, int i2) {
        this.a = ik3Var;
        this.b = pq2Var;
        this.c = i;
        this.d = i2;
        if (i != Integer.MAX_VALUE) {
            this.m = new ArrayDeque(i);
        }
        this.i = new AtomicReference(o);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.f) {
            return;
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null ObservableSource");
            qo2 qo2Var = (qo2) objA;
            if (this.c != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i = this.n;
                        if (i == this.c) {
                            ((ArrayDeque) this.m).offer(qo2Var);
                            return;
                        }
                        this.n = i + 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j(qo2Var);
        } catch (Throwable th2) {
            lc4.a(th2);
            this.j.c();
            a(th2);
        }
    }

    public final void b(int i) {
        while (true) {
            int i2 = i - 1;
            if (i == 0) {
                return;
            }
            synchronized (this) {
                try {
                    qo2 qo2Var = (qo2) ((ArrayDeque) this.m).poll();
                    if (qo2Var == null) {
                        this.n--;
                    } else {
                        j(qo2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = i2;
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.j, gc0Var)) {
            this.j = gc0Var;
            this.a.c(this);
        }
    }

    public final void d(x9 x9Var) {
        x9[] x9VarArr;
        x9[] x9VarArr2;
        do {
            x9VarArr = (x9[]) this.i.get();
            int length = x9VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (x9VarArr[i] == x9Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                x9VarArr2 = o;
            } else {
                x9[] x9VarArr3 = new x9[length - 1];
                System.arraycopy(x9VarArr, 0, x9VarArr3, 0, i);
                System.arraycopy(x9VarArr, i + 1, x9VarArr3, i, (length - i) - 1);
                x9VarArr2 = x9VarArr3;
            }
        } while (!a0.d1.a(this.i, x9VarArr, x9VarArr2));
    }

    public final void j(qo2 qo2Var) {
        boolean z;
        x9[] x9VarArr;
        x9[] x9VarArr2;
        do {
            z = false;
            if (!(qo2Var instanceof f72)) {
                this.k++;
                x9 x9Var = new x9(this);
                do {
                    x9VarArr = (x9[]) this.i.get();
                    if (x9VarArr == p) {
                        d04.a(x9Var);
                        return;
                    }
                    int length = x9VarArr.length;
                    x9VarArr2 = new x9[length + 1];
                    System.arraycopy(x9VarArr, 0, x9VarArr2, 0, length);
                    x9VarArr2[length] = x9Var;
                } while (!a0.d1.a(this.i, x9VarArr, x9VarArr2));
                qo2Var.d(x9Var);
                return;
            }
            try {
                Object obj = ((f72) qo2Var).get();
                if (obj != null) {
                    if (get() == 0 && compareAndSet(0, 1)) {
                        this.a.a(obj);
                        if (decrementAndGet() != 0) {
                        }
                    } else {
                        zy2 iv3Var = this.e;
                        if (iv3Var == null) {
                            iv3Var = this.c == Integer.MAX_VALUE ? new iv3(this.d) : new nl3(this.c);
                            this.e = iv3Var;
                        }
                        iv3Var.offer(obj);
                        if (getAndIncrement() != 0) {
                            return;
                        }
                    }
                    n();
                }
            } catch (Throwable th) {
                lc4.a(th);
                this.g.e(th);
                m();
            }
            if (this.c == Integer.MAX_VALUE) {
                return;
            }
            synchronized (this) {
                try {
                    qo2Var = (qo2) ((ArrayDeque) this.m).poll();
                    if (qo2Var == null) {
                        this.n--;
                        z = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (!z);
        m();
    }

    public final boolean k() {
        if (this.h) {
            return true;
        }
        if (((Throwable) this.g.get()) == null) {
            return false;
        }
        l();
        this.g.d(this.a);
        return true;
    }

    public final boolean l() {
        this.j.c();
        AtomicReference atomicReference = this.i;
        x9[] x9VarArr = p;
        x9[] x9VarArr2 = (x9[]) atomicReference.getAndSet(x9VarArr);
        if (x9VarArr2 == x9VarArr) {
            return false;
        }
        for (x9 x9Var : x9VarArr2) {
            x9Var.getClass();
            d04.a(x9Var);
        }
        return true;
    }

    public final void m() {
        if (getAndIncrement() == 0) {
            n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8 A[PHI: r4
  0x00c8: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00ae, B:66:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    public final void n() {
        int size;
        boolean z;
        ik3 ik3Var = this.a;
        int iAddAndGet = 1;
        while (!k()) {
            zy2 zy2Var = this.e;
            int i = 0;
            if (zy2Var != null) {
                while (!k()) {
                    Object objPoll = zy2Var.poll();
                    if (objPoll != null) {
                        ik3Var.a(objPoll);
                        i++;
                    }
                }
                return;
            }
            if (i == 0) {
                boolean z2 = this.f;
                zy2 zy2Var2 = this.e;
                x9[] x9VarArr = (x9[]) this.i.get();
                int length = x9VarArr.length;
                if (this.c != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = ((ArrayDeque) this.m).size();
                    }
                } else {
                    size = 0;
                }
                if (z2 && ((zy2Var2 == null || zy2Var2.isEmpty()) && length == 0 && size == 0)) {
                    this.g.d(this.a);
                    return;
                }
                if (length != 0) {
                    int iMin = Math.min(length - 1, this.l);
                    for (int i2 = 0; i2 < length; i2++) {
                        if (k()) {
                            return;
                        }
                        x9 x9Var = x9VarArr[iMin];
                        t83 t83Var = x9Var.c;
                        if (t83Var != null) {
                            do {
                                try {
                                    Object objPoll2 = t83Var.poll();
                                    if (objPoll2 == null) {
                                        z = x9Var.b;
                                        t83 t83Var2 = x9Var.c;
                                        if (z && (t83Var2 == null || t83Var2.isEmpty())) {
                                            d(x9Var);
                                            i++;
                                        }
                                        iMin++;
                                        if (iMin == length) {
                                            iMin = 0;
                                        }
                                    } else {
                                        ik3Var.a(objPoll2);
                                    }
                                } catch (Throwable th) {
                                    lc4.a(th);
                                    d04.a(x9Var);
                                    this.g.e(th);
                                    if (k()) {
                                        return;
                                    }
                                    d(x9Var);
                                    i++;
                                    iMin++;
                                    if (iMin == length) {
                                    }
                                }
                            } while (!k());
                            return;
                        }
                        z = x9Var.b;
                        t83 t83Var3 = x9Var.c;
                        if (z) {
                            d(x9Var);
                            i++;
                        }
                        iMin++;
                        if (iMin == length) {
                            iMin = 0;
                        }
                    }
                    this.l = iMin;
                }
                if (i == 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.c != Integer.MAX_VALUE) {
                    b(i);
                }
            } else if (this.c != Integer.MAX_VALUE) {
                b(i);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.h;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.h = true;
        if (l()) {
            this.g.a();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.f) {
            ud0.g(th);
        } else if (this.g.e(th)) {
            this.f = true;
            m();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        m();
    }
}
