package hk0;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xg extends ak {
    public final k3 e;

    public xg(rm rmVar, k3 k3Var) {
        super(rmVar);
        this.e = k3Var;
    }

    @Override // hk0.a1
    public final Object d() {
        Object objD = this.c.d();
        if (objD == null) {
            return null;
        }
        Object objApply = this.e.apply(objD);
        Objects.requireNonNull(objApply, "The mapper function returned a null value.");
        return objApply;
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        if (this.d) {
            return;
        }
        try {
            Object objApply = this.e.apply(obj);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            this.a.onNext(objApply);
        } catch (Throwable th) {
            gd.a(th);
            this.b.b();
            onError(th);
        }
    }
}
