package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class an extends sn {
    public static final dm[] g = new dm[0];
    public static final dm[] h = new dm[0];
    public final AtomicReference a;
    public final AtomicReference b;
    public final Lock c;
    public final Lock d;
    public final AtomicReference e;
    public long f;

    public an(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(g);
        this.a = new AtomicReference(obj);
        this.e = new AtomicReference();
    }

    public static an p(Object obj) {
        Objects.requireNonNull(obj, "defaultValue is null");
        return new an(obj);
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (this.e.get() != null) {
            p4Var.b();
        }
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        dm[] dmVarArr;
        dm[] dmVarArr2;
        dm dmVar = new dm(rmVar, this);
        rmVar.a(dmVar);
        do {
            dmVarArr = (dm[]) this.b.get();
            if (dmVarArr == h) {
                Throwable th = (Throwable) this.e.get();
                if (th == cc.a) {
                    rmVar.onComplete();
                    return;
                } else {
                    rmVar.onError(th);
                    return;
                }
            }
            int length = dmVarArr.length;
            dmVarArr2 = new dm[length + 1];
            System.arraycopy(dmVarArr, 0, dmVarArr2, 0, length);
            dmVarArr2[length] = dmVar;
        } while (!a0.d1.a(this.b, dmVarArr, dmVarArr2));
        if (dmVar.g) {
            q(dmVar);
            return;
        }
        if (dmVar.g) {
            return;
        }
        synchronized (dmVar) {
            try {
                if (!dmVar.g && !dmVar.c) {
                    an anVar = dmVar.b;
                    Lock lock = anVar.c;
                    lock.lock();
                    dmVar.h = anVar.f;
                    Object obj = anVar.a.get();
                    lock.unlock();
                    dmVar.d = obj != null;
                    dmVar.c = true;
                    if (obj == null || dmVar.a(obj)) {
                        return;
                    }
                    dmVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // hk0.rm
    public final void onComplete() {
        if (a0.d1.a(this.e, (Object) null, cc.a)) {
            on onVar = on.COMPLETE;
            this.d.lock();
            this.f++;
            this.a.lazySet(onVar);
            this.d.unlock();
            for (dm dmVar : (dm[]) this.b.getAndSet(h)) {
                dmVar.a(onVar, this.f);
            }
        }
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        cc.a(th, "onError called with a null Throwable.");
        if (!a0.d1.a(this.e, (Object) null, th)) {
            w.f(th);
            return;
        }
        qm qmVar = new qm(th);
        this.d.lock();
        this.f++;
        this.a.lazySet(qmVar);
        this.d.unlock();
        for (dm dmVar : (dm[]) this.b.getAndSet(h)) {
            dmVar.a(qmVar, this.f);
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        cc.a(obj, "onNext called with a null value.");
        if (this.e.get() != null) {
            return;
        }
        this.d.lock();
        this.f++;
        this.a.lazySet(obj);
        this.d.unlock();
        for (dm dmVar : (dm[]) this.b.get()) {
            dmVar.a(obj, this.f);
        }
    }

    public final void q(dm dmVar) {
        dm[] dmVarArr;
        dm[] dmVarArr2;
        do {
            dmVarArr = (dm[]) this.b.get();
            int length = dmVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (dmVarArr[i] == dmVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                dmVarArr2 = g;
            } else {
                dm[] dmVarArr3 = new dm[length - 1];
                System.arraycopy(dmVarArr, 0, dmVarArr3, 0, i);
                System.arraycopy(dmVarArr, i + 1, dmVarArr3, i, (length - i) - 1);
                dmVarArr2 = dmVarArr3;
            }
        } while (!a0.d1.a(this.b, dmVarArr, dmVarArr2));
    }

    public final Object r() {
        Object obj = this.a.get();
        if (obj == on.COMPLETE || (obj instanceof qm)) {
            return null;
        }
        return obj;
    }
}
