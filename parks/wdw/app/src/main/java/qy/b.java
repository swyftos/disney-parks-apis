package qy;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<com.disney.wdpro.hawkeye.domain.guest_products.repository.g> {
    private final a module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> repoProvider;

    private b(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        this.module = aVar;
        this.repoProvider = jVar;
    }

    public static b a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.h> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.repository.g c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.h hVar) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.repository.g) jm0.i.e(aVar.a(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.repository.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.h) this.repoProvider.get());
    }
}
