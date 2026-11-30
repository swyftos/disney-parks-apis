package hk0;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gi extends AtomicBoolean implements ck, p4 {
    public final j2 a;
    public final ck b;
    public final AtomicInteger c;

    public gi(ck ckVar, j2 j2Var, AtomicInteger atomicInteger) {
        this.b = ckVar;
        this.a = j2Var;
        this.c = atomicInteger;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        this.a.a(p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        this.a.b();
        set(true);
    }

    @Override // hk0.ck
    public final void onComplete() {
        if (this.c.decrementAndGet() == 0) {
            this.b.onComplete();
        }
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        this.a.b();
        if (compareAndSet(false, true)) {
            this.b.onError(th);
        } else {
            w.f(th);
        }
    }
}
