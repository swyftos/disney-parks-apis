package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f0 implements dl0.e<g> {
    private final dl0.j<k> eventDetailConfigProvider;
    private final m module;

    private f0(m mVar, dl0.j<k> jVar) {
        this.module = mVar;
        this.eventDetailConfigProvider = jVar;
    }

    public static f0 a(m mVar, dl0.j<k> jVar) {
        return new f0(mVar, jVar);
    }

    public static g c(m mVar, k kVar) {
        return (g) dl0.i.e(mVar.s(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (k) this.eventDetailConfigProvider.get());
    }
}
