package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sd extends AtomicReference implements ck, p4 {
    public final /* synthetic */ oe a;

    public sd(oe oeVar) {
        this.a = oeVar;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        d9.b(this, p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        d9.a((AtomicReference) this);
    }

    @Override // hk0.ck
    public final void onComplete() {
        oe oeVar = this.a;
        oeVar.e.c(this);
        oeVar.onComplete();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        oe oeVar = this.a;
        oeVar.e.c(this);
        oeVar.onError(th);
    }
}
