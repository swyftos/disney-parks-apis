package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q0 implements dl0.e<bt.x1> {
    private final dl0.j<bt.e> defaultFinderDetailConfigurationProvider;
    private final d module;

    private q0(d dVar, dl0.j<bt.e> jVar) {
        this.module = dVar;
        this.defaultFinderDetailConfigurationProvider = jVar;
    }

    public static q0 a(d dVar, dl0.j<bt.e> jVar) {
        return new q0(dVar, jVar);
    }

    public static bt.x1 c(d dVar, bt.e eVar) {
        return (bt.x1) dl0.i.e(dVar.N(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.x1 get() {
        return c(this.module, (bt.e) this.defaultFinderDetailConfigurationProvider.get());
    }
}
