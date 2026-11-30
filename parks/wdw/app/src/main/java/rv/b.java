package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<hr.b<lr.a.b.a>> {
    private final jm0.j<hr.b<lr.a>> configurationRepositoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final a module;

    private b(a aVar, jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = aVar;
        this.configurationRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static b a(a aVar, jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static hr.b<lr.a.b.a> c(a aVar, hr.b<lr.a> bVar, com.disney.wdpro.analytics.o oVar) {
        return (hr.b) jm0.i.e(aVar.a(bVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<lr.a.b.a> get() {
        return c(this.module, (hr.b) this.configurationRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
