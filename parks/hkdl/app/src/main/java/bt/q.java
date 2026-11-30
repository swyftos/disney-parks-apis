package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q implements dl0.e<g> {
    private final dl0.j<a> attractionDetailConfigProvider;
    private final m module;

    private q(m mVar, dl0.j<a> jVar) {
        this.module = mVar;
        this.attractionDetailConfigProvider = jVar;
    }

    public static q a(m mVar, dl0.j<a> jVar) {
        return new q(mVar, jVar);
    }

    public static g c(m mVar, a aVar) {
        return (g) dl0.i.e(mVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (a) this.attractionDetailConfigProvider.get());
    }
}
