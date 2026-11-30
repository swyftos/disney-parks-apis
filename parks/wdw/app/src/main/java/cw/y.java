package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<gt.a> {
    private final x module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> repoProvider;

    private y(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar) {
        this.module = xVar;
        this.repoProvider = jVar;
    }

    public static y a(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar) {
        return new y(xVar, jVar);
    }

    public static gt.a c(x xVar, com.disney.wdpro.hawkeye.domain.theme.repository.a aVar) {
        return (gt.a) jm0.i.e(xVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gt.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.theme.repository.a) this.repoProvider.get());
    }
}
