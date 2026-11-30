package pv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<com.disney.wdpro.hawkeye.domain.theme.repository.a> {
    private final k module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> repoProvider;

    private m(k kVar, tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> jVar) {
        this.module = kVar;
        this.repoProvider = jVar;
    }

    public static m a(k kVar, tk0.j<com.disney.wdpro.hawkeye.domain.theme.repository.b> jVar) {
        return new m(kVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.theme.repository.a c(k kVar, com.disney.wdpro.hawkeye.domain.theme.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.theme.repository.a) tk0.i.e(kVar.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.theme.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.theme.repository.b) this.repoProvider.get());
    }
}
