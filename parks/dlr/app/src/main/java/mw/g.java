package mw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> {
    private final e module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> repoProvider;

    private g(e eVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        this.module = eVar;
        this.repoProvider = jVar;
    }

    public static g a(e eVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        return new g(eVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.g c(e eVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.h hVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.g) tk0.i.e(eVar.b(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.h) this.repoProvider.get());
    }
}
