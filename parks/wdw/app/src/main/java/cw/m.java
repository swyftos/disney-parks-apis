package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<com.disney.wdpro.hawkeye.domain.theme.repository.a> {
    private final k module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> repoProvider;

    private m(k kVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> jVar) {
        this.module = kVar;
        this.repoProvider = jVar;
    }

    public static m a(k kVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> jVar) {
        return new m(kVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.theme.repository.a c(k kVar, com.disney.wdpro.hawkeye.domain.theme.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.theme.repository.a) jm0.i.e(kVar.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.theme.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.theme.repository.b) this.repoProvider.get());
    }
}
