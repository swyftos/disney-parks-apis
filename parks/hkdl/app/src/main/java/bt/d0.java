package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d0 implements dl0.e<g> {
    private final dl0.j<j> entertainmentDetailConfigProvider;
    private final m module;

    private d0(m mVar, dl0.j<j> jVar) {
        this.module = mVar;
        this.entertainmentDetailConfigProvider = jVar;
    }

    public static d0 a(m mVar, dl0.j<j> jVar) {
        return new d0(mVar, jVar);
    }

    public static g c(m mVar, j jVar) {
        return (g) dl0.i.e(mVar.q(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (j) this.entertainmentDetailConfigProvider.get());
    }
}
