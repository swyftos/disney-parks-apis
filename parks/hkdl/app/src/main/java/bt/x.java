package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x implements dl0.e<g> {
    private final dl0.j<h> diningDetailConfigProvider;
    private final m module;

    private x(m mVar, dl0.j<h> jVar) {
        this.module = mVar;
        this.diningDetailConfigProvider = jVar;
    }

    public static x a(m mVar, dl0.j<h> jVar) {
        return new x(mVar, jVar);
    }

    public static g c(m mVar, h hVar) {
        return (g) dl0.i.e(mVar.k(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (h) this.diningDetailConfigProvider.get());
    }
}
