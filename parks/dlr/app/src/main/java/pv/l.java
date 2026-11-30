package pv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> {
    private final k module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> repoProvider;

    private l(k kVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        this.module = kVar;
        this.repoProvider = jVar;
    }

    public static l a(k kVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        return new l(kVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.a c(k kVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.a) tk0.i.e(kVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.b) this.repoProvider.get());
    }
}
