package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lg0 extends AtomicInteger implements gc0 {
    public final ik3 a;
    public final pq2 b;
    public final yq0[] c;
    public final Object[] d;
    public volatile boolean e;

    public lg0(ik3 ik3Var, pq2 pq2Var, int i) {
        this.a = ik3Var;
        this.b = pq2Var;
        this.c = new yq0[i];
        this.d = new Object[i];
    }

    public final void a() {
        for (yq0 yq0Var : this.c) {
            d04.a(yq0Var.e);
        }
    }

    public final void b(qo2[] qo2VarArr, int i) {
        yq0[] yq0VarArr = this.c;
        int length = yq0VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            yq0VarArr[i2] = new yq0(this, i);
        }
        lazySet(0);
        this.a.c(this);
        for (int i3 = 0; i3 < length && !this.e; i3++) {
            qo2VarArr[i3].d(yq0VarArr[i3]);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        a();
        if (getAndIncrement() == 0) {
            k();
        }
    }

    public final void k() {
        for (yq0 yq0Var : this.c) {
            yq0Var.b.clear();
        }
    }

    public final void l() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        yq0[] yq0VarArr = this.c;
        ik3 ik3Var = this.a;
        Object[] objArr = this.d;
        int iAddAndGet = 1;
        while (true) {
            int i = 0;
            int i2 = 0;
            for (yq0 yq0Var : yq0VarArr) {
                if (objArr[i2] == null) {
                    boolean z = yq0Var.c;
                    Object objPoll = yq0Var.b.poll();
                    boolean z2 = objPoll == null;
                    if (this.e) {
                        k();
                        a();
                        return;
                    }
                    if (z) {
                        Throwable th2 = yq0Var.d;
                        if (th2 != null) {
                            this.e = true;
                            k();
                            a();
                            ik3Var.a(th2);
                            return;
                        }
                        if (z2) {
                            this.e = true;
                            k();
                            a();
                            ik3Var.a();
                            return;
                        }
                    }
                    if (z2) {
                        i++;
                    } else {
                        objArr[i2] = objPoll;
                    }
                } else if (yq0Var.c && (th = yq0Var.d) != null) {
                    this.e = true;
                    k();
                    a();
                    ik3Var.a(th);
                    return;
                }
                i2++;
            }
            if (i != 0) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objA = this.b.a(objArr.clone());
                    Objects.requireNonNull(objA, "The zipper returned a null value");
                    ik3Var.a(objA);
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th3) {
                    lc4.a(th3);
                    k();
                    a();
                    ik3Var.a(th3);
                    return;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.e;
    }
}
