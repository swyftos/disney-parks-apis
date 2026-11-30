package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t implements dl0.e<g> {
    private final dl0.j<c> characterDetailConfigProvider;
    private final m module;

    private t(m mVar, dl0.j<c> jVar) {
        this.module = mVar;
        this.characterDetailConfigProvider = jVar;
    }

    public static t a(m mVar, dl0.j<c> jVar) {
        return new t(mVar, jVar);
    }

    public static g c(m mVar, c cVar) {
        return (g) dl0.i.e(mVar.g(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (c) this.characterDetailConfigProvider.get());
    }
}
