package ry;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<com.disney.wdpro.hawkeye.domain.link.usecase.a> {
    private final n module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.a> repoProvider;

    private o(n nVar, jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.a> jVar) {
        this.module = nVar;
        this.repoProvider = jVar;
    }

    public static o a(n nVar, jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.a> jVar) {
        return new o(nVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.link.usecase.a c(n nVar, com.disney.wdpro.hawkeye.domain.link.repository.a aVar) {
        return (com.disney.wdpro.hawkeye.domain.link.usecase.a) jm0.i.e(nVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.link.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.link.repository.a) this.repoProvider.get());
    }
}
