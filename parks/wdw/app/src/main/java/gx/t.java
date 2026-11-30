package gx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<com.disney.wdpro.hawkeye.domain.media.a> {
    private final jm0.j<MADispatchers> maDispatchersProvider;
    private final s module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> productRepositoryProvider;
    private final jm0.j<bt.c> reporterProvider;

    private t(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar, jm0.j<MADispatchers> jVar2, jm0.j<bt.c> jVar3) {
        this.module = sVar;
        this.productRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static t a(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.b> jVar, jm0.j<MADispatchers> jVar2, jm0.j<bt.c> jVar3) {
        return new t(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.a c(s sVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.b bVar, MADispatchers mADispatchers, bt.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.a) jm0.i.e(sVar.a(bVar, mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.b) this.productRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get(), (bt.c) this.reporterProvider.get());
    }
}
