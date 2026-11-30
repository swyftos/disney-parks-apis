package kw;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> {
    private final j<MADispatchers> dispatchersProvider;
    private final j<com.disney.wdpro.hawkeye.domain.media.a> getProductUseCaseProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final a module;

    private b(a aVar, j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<com.disney.wdpro.hawkeye.domain.media.a> jVar2, j<MADispatchers> jVar3) {
        this.module = aVar;
        this.headlessApiProvider = jVar;
        this.getProductUseCaseProvider = jVar2;
        this.dispatchersProvider = jVar3;
    }

    public static b a(a aVar, j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<com.disney.wdpro.hawkeye.domain.media.a> jVar2, j<MADispatchers> jVar3) {
        return new b(aVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f c(a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.media.a aVar2, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) i.e(aVar.a(cVar, aVar2, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.hawkeye.domain.media.a) this.getProductUseCaseProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
