package hk0;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ed extends AtomicInteger implements ck, p4 {
    public final ck a;
    public final AtomicBoolean b;
    public final j2 c;

    public ed(ck ckVar, AtomicBoolean atomicBoolean, j2 j2Var, int i) {
        this.a = ckVar;
        this.b = atomicBoolean;
        this.c = j2Var;
        lazySet(i);
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        this.c.a(p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        this.c.b();
        this.b.set(true);
    }

    @Override // hk0.ck
    public final void onComplete() {
        if (decrementAndGet() == 0) {
            this.a.onComplete();
        }
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        this.c.b();
        if (this.b.compareAndSet(false, true)) {
            this.a.onError(th);
        } else {
            w.f(th);
        }
    }
}
