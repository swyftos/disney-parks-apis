package tw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class t implements tk0.e<com.disney.wdpro.hawkeye.domain.media.a> {
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final s module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> productRepositoryProvider;
    private final tk0.j<os.c> reporterProvider;

    private t(s sVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.c> jVar3) {
        this.module = sVar;
        this.productRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static t a(s sVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.c> jVar3) {
        return new t(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.a c(s sVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.b bVar, MADispatchers mADispatchers, os.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.a) tk0.i.e(sVar.a(bVar, mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.b) this.productRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get(), (os.c) this.reporterProvider.get());
    }
}
