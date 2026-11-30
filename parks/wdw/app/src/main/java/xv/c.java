package xv;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<com.disney.wdpro.hawkeye.domain.products.repository.b> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.c> implProvider;
    private final a module;

    private c(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.c> jVar) {
        this.module = aVar;
        this.implProvider = jVar;
    }

    public static c a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.c> jVar) {
        return new c(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.products.repository.b c(a aVar, com.disney.wdpro.hawkeye.domain.products.repository.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.products.repository.b) jm0.i.e(aVar.b(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.repository.b get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.c) this.implProvider.get());
    }
}
