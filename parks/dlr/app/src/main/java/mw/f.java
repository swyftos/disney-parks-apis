package mw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> {
    private final e module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> repoProvider;

    private f(e eVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        this.module = eVar;
        this.repoProvider = jVar;
    }

    public static f a(e eVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        return new f(eVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.a c(e eVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.a) tk0.i.e(eVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.b) this.repoProvider.get());
    }
}
