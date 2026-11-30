package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class py2 extends AtomicReference implements ku3 {
    public final ho2 a;
    public final int b;
    public final int c;
    public final int d;
    public int e;

    public py2(ho2 ho2Var, int i, int i2) {
        this.a = ho2Var;
        this.b = i;
        this.c = i2;
        this.d = i2 - (i2 >> 2);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        boolean z;
        ho2 ho2Var = this.a;
        int i = this.b;
        synchronized (ho2Var) {
            try {
                Object[] objArr = ho2Var.e;
                int i2 = ho2Var.g;
                if (objArr[i] == null) {
                    i2++;
                    ho2Var.g = i2;
                }
                objArr[i] = obj;
                if (objArr.length == i2) {
                    ho2Var.d.a(ho2Var.c[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            ho2Var.c[i].b();
        } else {
            ho2Var.g();
        }
    }

    public final void b() {
        int i = this.e + 1;
        if (i != this.d) {
            this.e = i;
        } else {
            this.e = 0;
            ((at0) get()).a(i);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        long j = this.c;
        if (xc1.a(this, at0Var)) {
            at0Var.a(j);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        ho2 ho2Var = this.a;
        if (z14.d(ho2Var.l, th)) {
            ho2Var.f();
            ho2Var.k = true;
            ho2Var.g();
            return;
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        int i;
        ho2 ho2Var = this.a;
        int i2 = this.b;
        synchronized (ho2Var) {
            try {
                Object[] objArr = ho2Var.e;
                if (objArr[i2] == null || (i = ho2Var.h + 1) == objArr.length) {
                    ho2Var.k = true;
                    ho2Var.g();
                } else {
                    ho2Var.h = i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
