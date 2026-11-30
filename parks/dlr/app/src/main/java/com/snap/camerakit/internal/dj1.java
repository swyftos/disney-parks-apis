package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dj1 extends AtomicInteger implements gc0 {
    public final ik3 a;
    public final pq2 b;
    public final y81[] c;
    public Object[] d;
    public final iv3 e;
    public volatile boolean f;
    public volatile boolean g;
    public final gu3 h = new gu3();
    public int i;
    public int j;

    public dj1(ik3 ik3Var, pq2 pq2Var, int i, int i2) {
        this.a = ik3Var;
        this.b = pq2Var;
        this.d = new Object[i];
        y81[] y81VarArr = new y81[i];
        for (int i3 = 0; i3 < i; i3++) {
            y81VarArr[i3] = new y81(this, i3);
        }
        this.c = y81VarArr;
        this.e = new iv3(i2);
    }

    public final void a() {
        for (y81 y81Var : this.c) {
            y81Var.getClass();
            d04.a(y81Var);
        }
    }

    public final void b(iv3 iv3Var) {
        synchronized (this) {
            this.d = null;
        }
        iv3Var.clear();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        k();
    }

    public final void k() {
        if (getAndIncrement() != 0) {
            return;
        }
        iv3 iv3Var = this.e;
        ik3 ik3Var = this.a;
        int iAddAndGet = 1;
        while (!this.f) {
            if (this.h.get() != null) {
                a();
                b(iv3Var);
                this.h.d(ik3Var);
                return;
            }
            boolean z = this.g;
            Object[] objArr = (Object[]) iv3Var.poll();
            boolean z2 = objArr == null;
            if (z && z2) {
                b(iv3Var);
                this.h.d(ik3Var);
                return;
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objA = this.b.a(objArr);
                    Objects.requireNonNull(objA, "The combiner returned a null value");
                    ik3Var.a(objA);
                } catch (Throwable th) {
                    lc4.a(th);
                    this.h.e(th);
                    a();
                    b(iv3Var);
                    this.h.d(ik3Var);
                    return;
                }
            }
        }
        b(iv3Var);
        this.h.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f;
    }
}
