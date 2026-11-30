package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a4 extends AtomicReference implements t7, ck, p4 {
    public final ck a;
    public final k3 b;

    public a4(ck ckVar, k3 k3Var) {
        this.a = ckVar;
        this.b = k3Var;
    }

    @Override // hk0.t7, hk0.ck
    public final void a(p4 p4Var) {
        d9.a((AtomicReference) this, p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        d9.a((AtomicReference) this);
    }

    public final boolean c() {
        return d9.a((p4) get());
    }

    @Override // hk0.ck
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // hk0.t7, hk0.ck
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // hk0.t7
    public final void a(Object obj) {
        try {
            Object objApply = this.b.apply(obj);
            Objects.requireNonNull(objApply, "The mapper returned a null CompletableSource");
            cp cpVar = (cp) objApply;
            if (c()) {
                return;
            }
            ((g) cpVar).l(this);
        } catch (Throwable th) {
            gd.a(th);
            this.a.onError(th);
        }
    }
}
