package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ho2 extends tg2 {
    public final ku3 a;
    public final pq2 b;
    public final py2[] c;
    public final iv3 d;
    public final Object[] e;
    public boolean f;
    public int g;
    public int h;
    public volatile boolean i;
    public final AtomicLong j;
    public volatile boolean k;
    public final gu3 l;

    public ho2(ku3 ku3Var, pq2 pq2Var, int i, int i2) {
        this.a = ku3Var;
        this.b = pq2Var;
        py2[] py2VarArr = new py2[i];
        for (int i3 = 0; i3 < i; i3++) {
            py2VarArr[i3] = new py2(this, i3, i2);
        }
        this.c = py2VarArr;
        this.e = new Object[i];
        this.d = new iv3(i2);
        this.j = new AtomicLong();
        this.l = new gu3();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.j, j);
            g();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.i = true;
        f();
        g();
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.d.clear();
    }

    public final boolean e(boolean z, boolean z2, ku3 ku3Var, iv3 iv3Var) {
        if (this.i) {
            f();
            iv3Var.clear();
            this.l.a();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable thC = z14.c(this.l);
        if (thC != null && thC != z14.a) {
            f();
            iv3Var.clear();
            ku3Var.a(thC);
            return true;
        }
        if (!z2) {
            return false;
        }
        f();
        ku3Var.a();
        return true;
    }

    public final void f() {
        for (py2 py2Var : this.c) {
            py2Var.getClass();
            xc1.a(py2Var);
        }
    }

    public final void g() {
        if (getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        if (this.f) {
            ku3 ku3Var = this.a;
            iv3 iv3Var = this.d;
            while (!this.i) {
                Throwable th = (Throwable) this.l.get();
                if (th != null) {
                    iv3Var.clear();
                    ku3Var.a(th);
                    return;
                }
                boolean z = this.k;
                boolean zIsEmpty = iv3Var.isEmpty();
                if (!zIsEmpty) {
                    ku3Var.a((Object) null);
                }
                if (z && zIsEmpty) {
                    ku3Var.a();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            iv3Var.clear();
            return;
        }
        ku3 ku3Var2 = this.a;
        iv3 iv3Var2 = this.d;
        int iAddAndGet2 = 1;
        do {
            long j = this.j.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z2 = this.k;
                Object objPoll = iv3Var2.poll();
                boolean z3 = objPoll == null;
                if (e(z2, z3, ku3Var2, iv3Var2)) {
                    return;
                }
                if (z3) {
                    break;
                }
                try {
                    Object objA = this.b.a((Object[]) iv3Var2.poll());
                    Objects.requireNonNull(objA, "The combiner returned a null value");
                    ku3Var2.a(objA);
                    ((py2) objPoll).b();
                    j2++;
                } catch (Throwable th2) {
                    lc4.a(th2);
                    f();
                    z14.d(this.l, th2);
                    ku3Var2.a(z14.c(this.l));
                    return;
                }
            }
            if (j2 == j && e(this.k, iv3Var2.isEmpty(), ku3Var2, iv3Var2)) {
                return;
            }
            if (j2 != 0 && j != LongCompanionObject.MAX_VALUE) {
                this.j.addAndGet(-j2);
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
        } while (iAddAndGet2 != 0);
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Object objPoll = this.d.poll();
        if (objPoll == null) {
            return null;
        }
        Object objA = this.b.a((Object[]) this.d.poll());
        Objects.requireNonNull(objA, "The combiner returned a null value");
        ((py2) objPoll).b();
        return objA;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        if ((i & 4) != 0) {
            return 0;
        }
        this.f = true;
        return 2;
    }
}
