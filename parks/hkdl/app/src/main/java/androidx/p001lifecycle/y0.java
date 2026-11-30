package androidx.p001lifecycle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
class y0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a f8596b;

    y0(Object obj) {
        this.f8595a = obj;
        this.f8596b = d.f8404c.c(obj.getClass());
    }

    @Override // androidx.p001lifecycle.b0
    public void onStateChanged(e0 e0Var, u.a aVar) {
        this.f8596b.a(e0Var, aVar, this.f8595a);
    }
}
