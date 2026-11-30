package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rp2 extends AtomicInteger implements at0 {
    public final ku3 a;
    public final zz2[] b;
    public final px c;
    public final AtomicLong d;
    public final gu3 e;
    public volatile boolean f;
    public final Object[] g;

    public rp2(ku3 ku3Var, px pxVar, int i, int i2) {
        this.a = ku3Var;
        this.c = pxVar;
        zz2[] zz2VarArr = new zz2[i];
        for (int i3 = 0; i3 < i; i3++) {
            zz2VarArr[i3] = new zz2(this, i2);
        }
        this.g = new Object[i];
        this.b = zz2VarArr;
        this.d = new AtomicLong();
        this.e = new gu3();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.d, j);
            c();
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
    }

    public final void c() {
        int i;
        long j;
        Object objPoll;
        Object objPoll2;
        if (getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        zz2[] zz2VarArr = this.b;
        int length = zz2VarArr.length;
        Object[] objArr = this.g;
        int iAddAndGet = 1;
        do {
            long j2 = this.d.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = 0;
                    break;
                }
                if (this.f) {
                    return;
                }
                if (this.e.get() != null) {
                    a();
                    this.e.b(ku3Var);
                    return;
                }
                boolean z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    zz2 zz2Var = zz2VarArr[i2];
                    if (objArr[i2] == null) {
                        boolean z2 = zz2Var.f;
                        t83 t83Var = zz2Var.d;
                        if (t83Var != null) {
                            try {
                                objPoll2 = t83Var.poll();
                            } catch (Throwable th) {
                                lc4.a(th);
                                this.e.e(th);
                                a();
                                this.e.b(ku3Var);
                                return;
                            }
                        } else {
                            objPoll2 = null;
                        }
                        boolean z3 = objPoll2 == null;
                        if (z2 && z3) {
                            a();
                            this.e.b(ku3Var);
                            return;
                        } else if (z3) {
                            z = true;
                        } else {
                            objArr[i2] = objPoll2;
                        }
                    }
                }
                j = 0;
                if (z) {
                    break;
                }
                try {
                    Object objA = this.c.a(objArr.clone());
                    Objects.requireNonNull(objA, "The zipper returned a null value");
                    ku3Var.a(objA);
                    j3++;
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th2) {
                    lc4.a(th2);
                    a();
                    this.e.e(th2);
                    this.e.b(ku3Var);
                    return;
                }
            }
            if (j2 == j3) {
                if (this.f) {
                    return;
                }
                if (this.e.get() != null) {
                    a();
                    this.e.b(ku3Var);
                    return;
                }
                for (int i3 = 0; i3 < length; i3++) {
                    zz2 zz2Var2 = zz2VarArr[i3];
                    if (objArr[i3] == null) {
                        boolean z4 = zz2Var2.f;
                        t83 t83Var2 = zz2Var2.d;
                        if (t83Var2 != null) {
                            try {
                                objPoll = t83Var2.poll();
                            } catch (Throwable th3) {
                                lc4.a(th3);
                                this.e.e(th3);
                                a();
                                this.e.b(ku3Var);
                                return;
                            }
                        } else {
                            objPoll = null;
                        }
                        boolean z5 = objPoll == null;
                        if (z4 && z5) {
                            a();
                            this.e.b(ku3Var);
                            return;
                        } else if (!z5) {
                            objArr[i3] = objPoll;
                        }
                    }
                }
            }
            if (j3 != j) {
                for (zz2 zz2Var3 : zz2VarArr) {
                    zz2Var3.a(j3);
                }
                if (j2 != LongCompanionObject.MAX_VALUE) {
                    this.d.addAndGet(-j3);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public final void a() {
        for (zz2 zz2Var : this.b) {
            zz2Var.getClass();
            xc1.a(zz2Var);
        }
    }
}
