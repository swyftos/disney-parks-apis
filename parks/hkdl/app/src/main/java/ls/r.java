package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r implements dl0.e<zs.k.e> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final d module;
    private final dl0.j<js.r> repositoryProvider;

    private r(d dVar, dl0.j<js.r> jVar, dl0.j<bp.a> jVar2) {
        this.module = dVar;
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static r a(d dVar, dl0.j<js.r> jVar, dl0.j<bp.a> jVar2) {
        return new r(dVar, jVar, jVar2);
    }

    public static zs.k.e c(d dVar, js.r rVar, bp.a aVar) {
        return (zs.k.e) dl0.i.e(dVar.o(rVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.k.e get() {
        return c(this.module, (js.r) this.repositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
