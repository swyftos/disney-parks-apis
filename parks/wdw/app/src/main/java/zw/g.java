package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> {
    private final e module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> repoProvider;

    private g(e eVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        this.module = eVar;
        this.repoProvider = jVar;
    }

    public static g a(e eVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        return new g(eVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.g c(e eVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.h hVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.g) jm0.i.e(eVar.b(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.h) this.repoProvider.get());
    }
}
