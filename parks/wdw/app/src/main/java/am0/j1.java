package am0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class j1 extends AtomicReference implements ck, p4 {
    public final ck a;
    public final cp b;

    public j1(ck ckVar, cp cpVar) {
        this.a = ckVar;
        this.b = cpVar;
    }

    @Override // am0.ck
    public final void a(p4 p4Var) {
        if (d9.b(this, p4Var)) {
            this.a.a(this);
        }
    }

    @Override // am0.p4
    public final void b() {
        d9.a((AtomicReference) this);
    }

    @Override // am0.ck
    public final void onComplete() {
        ((g) this.b).l(new g0(this, this.a));
    }

    @Override // am0.ck
    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
