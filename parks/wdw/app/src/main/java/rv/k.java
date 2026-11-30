package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class k implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.repository.a> {
    private final jm0.j<hr.b<lr.a.b.a>> configurationContentRepositoryProvider;
    private final j module;

    private k(j jVar, jm0.j<hr.b<lr.a.b.a>> jVar2) {
        this.module = jVar;
        this.configurationContentRepositoryProvider = jVar2;
    }

    public static k a(j jVar, jm0.j<hr.b<lr.a.b.a>> jVar2) {
        return new k(jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.repository.a c(j jVar, hr.b<lr.a.b.a> bVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.repository.a) jm0.i.e(jVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.repository.a get() {
        return c(this.module, (hr.b) this.configurationContentRepositoryProvider.get());
    }
}
