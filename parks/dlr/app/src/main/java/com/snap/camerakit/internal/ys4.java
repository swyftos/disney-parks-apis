package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ys4 extends ta1 {
    public static final Object[] h = new Object[0];
    public static final aj4[] i = new aj4[0];
    public static final aj4[] j = new aj4[0];
    public final AtomicReference b;
    public final Lock c;
    public final Lock d;
    public final AtomicReference e = new AtomicReference();
    public final AtomicReference f;
    public long g;

    public ys4() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(i);
        this.f = new AtomicReference();
    }

    public static ys4 J() {
        y7 y7Var = y7.a;
        ys4 ys4Var = new ys4();
        ys4Var.e.lazySet(y7Var);
        return ys4Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        aj4[] aj4VarArr;
        aj4[] aj4VarArr2;
        aj4 aj4Var = new aj4(ku3Var, this);
        ku3Var.d(aj4Var);
        do {
            aj4VarArr = (aj4[]) this.b.get();
            if (aj4VarArr == j) {
                Throwable th = (Throwable) this.f.get();
                if (th == z14.a) {
                    ku3Var.a();
                    return;
                } else {
                    ku3Var.a(th);
                    return;
                }
            }
            int length = aj4VarArr.length;
            aj4VarArr2 = new aj4[length + 1];
            System.arraycopy(aj4VarArr, 0, aj4VarArr2, 0, length);
            aj4VarArr2[length] = aj4Var;
        } while (!a0.d1.a(this.b, aj4VarArr, aj4VarArr2));
        if (aj4Var.g) {
            I(aj4Var);
            return;
        }
        if (aj4Var.g) {
            return;
        }
        synchronized (aj4Var) {
            try {
                if (aj4Var.g) {
                    return;
                }
                if (aj4Var.c) {
                    return;
                }
                ys4 ys4Var = aj4Var.b;
                Lock lock = ys4Var.c;
                lock.lock();
                aj4Var.h = ys4Var.g;
                Object obj = ys4Var.e.get();
                lock.unlock();
                aj4Var.d = obj != null;
                aj4Var.c = true;
                if (obj == null || aj4Var.b(obj)) {
                    return;
                }
                aj4Var.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void I(aj4 aj4Var) {
        aj4[] aj4VarArr;
        aj4[] aj4VarArr2;
        do {
            aj4VarArr = (aj4[]) this.b.get();
            int length = aj4VarArr.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (aj4VarArr[i2] == aj4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                aj4VarArr2 = i;
            } else {
                aj4[] aj4VarArr3 = new aj4[length - 1];
                System.arraycopy(aj4VarArr, 0, aj4VarArr3, 0, i2);
                System.arraycopy(aj4VarArr, i2 + 1, aj4VarArr3, i2, (length - i2) - 1);
                aj4VarArr2 = aj4VarArr3;
            }
        } while (!a0.d1.a(this.b, aj4VarArr, aj4VarArr2));
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (obj == null) {
            throw z14.a("onNext called with a null value.");
        }
        er3 er3Var = z14.a;
        if (this.f.get() != null) {
            return;
        }
        Lock lock = this.d;
        lock.lock();
        this.g++;
        this.e.lazySet(obj);
        lock.unlock();
        for (aj4 aj4Var : (aj4[]) this.b.get()) {
            aj4Var.c(obj, this.g);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (this.f.get() != null) {
            at0Var.b();
        } else {
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (th != null) {
            er3 er3Var = z14.a;
            if (!a0.d1.a(this.f, (Object) null, th)) {
                ud0.g(th);
                return;
            }
            ps5 ps5Var = new ps5(th);
            Lock lock = this.d;
            lock.lock();
            this.g++;
            this.e.lazySet(ps5Var);
            lock.unlock();
            for (aj4 aj4Var : (aj4[]) this.b.getAndSet(j)) {
                aj4Var.c(ps5Var, this.g);
            }
            return;
        }
        throw z14.a("onError called with a null Throwable.");
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (a0.d1.a(this.f, (Object) null, z14.a)) {
            l lVar = l.COMPLETE;
            Lock lock = this.d;
            lock.lock();
            this.g++;
            this.e.lazySet(lVar);
            lock.unlock();
            for (aj4 aj4Var : (aj4[]) this.b.getAndSet(j)) {
                aj4Var.c(lVar, this.g);
            }
        }
    }
}
