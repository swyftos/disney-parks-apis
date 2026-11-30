package sx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> {
    private final a module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.e> repoProvider;

    private e(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.e> jVar) {
        this.module = aVar;
        this.repoProvider = jVar;
    }

    public static e a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.e> jVar) {
        return new e(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.d c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.e eVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.d) tk0.i.e(aVar.d(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.e) this.repoProvider.get());
    }
}
