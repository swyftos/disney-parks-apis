package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u1 extends AtomicReference implements ku3, gc0 {
    public static final d15[] h = new d15[0];
    public static final d15[] i = new d15[0];
    public final cl5 a;
    public boolean b;
    public long f;
    public final AtomicReference g;
    public final AtomicInteger e = new AtomicInteger();
    public final AtomicReference c = new AtomicReference(h);
    public final AtomicBoolean d = new AtomicBoolean();

    public u1(cl5 cl5Var, AtomicReference atomicReference) {
        this.a = cl5Var;
        this.g = atomicReference;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.b) {
            return;
        }
        this.a.a(obj);
        for (d15 d15Var : (d15[]) this.c.get()) {
            this.a.b(d15Var);
        }
    }

    public final void b(d15 d15Var) {
        d15[] d15VarArr;
        d15[] d15VarArr2;
        do {
            d15VarArr = (d15[]) this.c.get();
            int length = d15VarArr.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (d15VarArr[i2].equals(d15Var)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                d15VarArr2 = h;
            } else {
                d15[] d15VarArr3 = new d15[length - 1];
                System.arraycopy(d15VarArr, 0, d15VarArr3, 0, i2);
                System.arraycopy(d15VarArr, i2 + 1, d15VarArr3, i2, (length - i2) - 1);
                d15VarArr2 = d15VarArr3;
            }
        } while (!a0.d1.a(this.c, d15VarArr, d15VarArr2));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.set(i);
        a0.d1.a(this.g, this, (Object) null);
        xc1.a(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this, at0Var)) {
            k();
            for (d15 d15Var : (d15[]) this.c.get()) {
                this.a.b(d15Var);
            }
        }
    }

    public final void k() {
        AtomicInteger atomicInteger = this.e;
        if (atomicInteger.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        while (!o()) {
            at0 at0Var = (at0) get();
            if (at0Var != null) {
                long j = this.f;
                long jMax = j;
                for (d15 d15Var : (d15[]) this.c.get()) {
                    jMax = Math.max(jMax, d15Var.d.get());
                }
                long j2 = jMax - j;
                if (j2 != 0) {
                    this.f = jMax;
                    at0Var.a(j2);
                }
            }
            iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.get() == i;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (!this.b) {
            this.b = true;
            this.a.a(th);
            for (d15 d15Var : (d15[]) this.c.getAndSet(i)) {
                this.a.b(d15Var);
            }
            return;
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.a();
        for (d15 d15Var : (d15[]) this.c.getAndSet(i)) {
            this.a.b(d15Var);
        }
    }
}
