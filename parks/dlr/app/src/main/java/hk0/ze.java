package hk0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ze implements ck {
    public final ck a;
    public final j2 b;
    public final xm c;
    public final AtomicInteger d;

    public ze(ck ckVar, j2 j2Var, xm xmVar, AtomicInteger atomicInteger) {
        this.a = ckVar;
        this.b = j2Var;
        this.c = xmVar;
        this.d = atomicInteger;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        this.b.a(p4Var);
    }

    public final void b() {
        if (this.d.decrementAndGet() == 0) {
            this.c.b(this.a);
        }
    }

    @Override // hk0.ck
    public final void onComplete() {
        b();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        if (this.c.d(th)) {
            b();
        }
    }
}
