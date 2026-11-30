package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> {
    private final k module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> repoProvider;

    private l(k kVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        this.module = kVar;
        this.repoProvider = jVar;
    }

    public static l a(k kVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar) {
        return new l(kVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.a c(k kVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.a) jm0.i.e(kVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.b) this.repoProvider.get());
    }
}
