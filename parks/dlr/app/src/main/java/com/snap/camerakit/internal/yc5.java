package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yc5 extends gy {
    public static final b35[] g = new b35[0];
    public static final b35[] h = new b35[0];
    public final AtomicReference a;
    public final AtomicReference b;
    public final Lock c;
    public final Lock d;
    public final AtomicReference e;
    public long f;

    public yc5(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(g);
        this.a = new AtomicReference(obj);
        this.e = new AtomicReference();
    }

    public static yc5 A0(Object obj) {
        Objects.requireNonNull(obj, "defaultValue is null");
        return new yc5(obj);
    }

    public final Object B0() {
        Object obj = this.a.get();
        if (obj == l.COMPLETE || (obj instanceof ps5)) {
            return null;
        }
        return obj;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (obj == null) {
            throw z14.a("onNext called with a null value.");
        }
        er3 er3Var = z14.a;
        if (this.e.get() != null) {
            return;
        }
        this.d.lock();
        this.f++;
        this.a.lazySet(obj);
        this.d.unlock();
        for (b35 b35Var : (b35[]) this.b.get()) {
            b35Var.c(obj, this.f);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (this.e.get() != null) {
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        b35[] b35VarArr;
        b35[] b35VarArr2;
        b35 b35Var = new b35(ik3Var, this);
        ik3Var.c(b35Var);
        do {
            b35VarArr = (b35[]) this.b.get();
            if (b35VarArr == h) {
                Throwable th = (Throwable) this.e.get();
                if (th == z14.a) {
                    ik3Var.a();
                    return;
                } else {
                    ik3Var.a(th);
                    return;
                }
            }
            int length = b35VarArr.length;
            b35VarArr2 = new b35[length + 1];
            System.arraycopy(b35VarArr, 0, b35VarArr2, 0, length);
            b35VarArr2[length] = b35Var;
        } while (!a0.d1.a(this.b, b35VarArr, b35VarArr2));
        if (b35Var.g) {
            z0(b35Var);
            return;
        }
        if (b35Var.g) {
            return;
        }
        synchronized (b35Var) {
            try {
                if (b35Var.g) {
                    return;
                }
                if (b35Var.c) {
                    return;
                }
                yc5 yc5Var = b35Var.b;
                Lock lock = yc5Var.c;
                lock.lock();
                b35Var.h = yc5Var.f;
                Object obj = yc5Var.a.get();
                lock.unlock();
                b35Var.d = obj != null;
                b35Var.c = true;
                if (obj == null || b35Var.b(obj)) {
                    return;
                }
                b35Var.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z0(b35 b35Var) {
        b35[] b35VarArr;
        b35[] b35VarArr2;
        do {
            b35VarArr = (b35[]) this.b.get();
            int length = b35VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (b35VarArr[i] == b35Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                b35VarArr2 = g;
            } else {
                b35[] b35VarArr3 = new b35[length - 1];
                System.arraycopy(b35VarArr, 0, b35VarArr3, 0, i);
                System.arraycopy(b35VarArr, i + 1, b35VarArr3, i, (length - i) - 1);
                b35VarArr2 = b35VarArr3;
            }
        } while (!a0.d1.a(this.b, b35VarArr, b35VarArr2));
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (th != null) {
            er3 er3Var = z14.a;
            if (!a0.d1.a(this.e, (Object) null, th)) {
                ud0.g(th);
                return;
            }
            ps5 ps5Var = new ps5(th);
            this.d.lock();
            this.f++;
            this.a.lazySet(ps5Var);
            this.d.unlock();
            for (b35 b35Var : (b35[]) this.b.getAndSet(h)) {
                b35Var.c(ps5Var, this.f);
            }
            return;
        }
        throw z14.a("onError called with a null Throwable.");
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (a0.d1.a(this.e, (Object) null, z14.a)) {
            l lVar = l.COMPLETE;
            this.d.lock();
            this.f++;
            this.a.lazySet(lVar);
            this.d.unlock();
            for (b35 b35Var : (b35[]) this.b.getAndSet(h)) {
                b35Var.c(lVar, this.f);
            }
        }
    }
}
