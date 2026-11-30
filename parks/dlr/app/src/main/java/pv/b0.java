package pv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b0 implements tk0.e<com.disney.wdpro.hawkeye.domain.media.a> {
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final x module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> productRepositoryProvider;
    private final tk0.j<os.c> reporterProvider;

    private b0(x xVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.c> jVar3) {
        this.module = xVar;
        this.productRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static b0 a(x xVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.c> jVar3) {
        return new b0(xVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.a c(x xVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.a aVar, MADispatchers mADispatchers, os.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.a) tk0.i.e(xVar.d(aVar, mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.a) this.productRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get(), (os.c) this.reporterProvider.get());
    }
}
