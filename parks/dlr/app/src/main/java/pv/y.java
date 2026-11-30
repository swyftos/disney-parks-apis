package pv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements tk0.e<ts.a> {
    private final x module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> repoProvider;

    private y(x xVar, tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar) {
        this.module = xVar;
        this.repoProvider = jVar;
    }

    public static y a(x xVar, tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar) {
        return new y(xVar, jVar);
    }

    public static ts.a c(x xVar, com.disney.wdpro.hawkeye.domain.theme.repository.a aVar) {
        return (ts.a) tk0.i.e(xVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ts.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.theme.repository.a) this.repoProvider.get());
    }
}
