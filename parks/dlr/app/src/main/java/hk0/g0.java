package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g0 implements ck {
    public final AtomicReference a;
    public final ck b;

    public g0(AtomicReference atomicReference, ck ckVar) {
        this.a = atomicReference;
        this.b = ckVar;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        d9.a(this.a, p4Var);
    }

    @Override // hk0.ck
    public final void onComplete() {
        this.b.onComplete();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
