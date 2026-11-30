package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<js.f> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c module;

    private i(c cVar, dl0.j<ln0.m> jVar, dl0.j<bp.a> jVar2) {
        this.module = cVar;
        this.dbManagerProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static i a(c cVar, dl0.j<ln0.m> jVar, dl0.j<bp.a> jVar2) {
        return new i(cVar, jVar, jVar2);
    }

    public static js.f c(c cVar, ln0.m mVar, bp.a aVar) {
        return (js.f) dl0.i.e(cVar.f(mVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.f get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
