package androidx.view;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Deprecated
class y0 implements b0 {
    private final Object a;
    private final d.a b;

    y0(Object obj) {
        this.a = obj;
        this.b = d.c.c(obj.getClass());
    }

    @Override // androidx.view.b0
    public void onStateChanged(e0 e0Var, u.a aVar) {
        this.b.a(e0Var, aVar, this.a);
    }
}
