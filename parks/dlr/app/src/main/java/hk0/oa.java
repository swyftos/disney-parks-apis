package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oa extends qo {
    public final y a;

    public oa(i9 i9Var) {
        this.a = i9Var;
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        try {
            th = (Throwable) cc.a(this.a.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            gd.a(th);
        }
        rmVar.a(ek.INSTANCE);
        rmVar.onError(th);
    }
}
