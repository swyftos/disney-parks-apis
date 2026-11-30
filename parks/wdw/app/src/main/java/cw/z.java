package cw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.a> getProductsProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final x module;

    private z(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<MADispatchers> jVar3) {
        this.module = xVar;
        this.getProductsProvider = jVar;
        this.headlessApiProvider = jVar2;
        this.dispatchersProvider = jVar3;
    }

    public static z a(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<MADispatchers> jVar3) {
        return new z(xVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f c(x xVar, com.disney.wdpro.hawkeye.domain.media.a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) jm0.i.e(xVar.b(aVar, cVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.a) this.getProductsProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
