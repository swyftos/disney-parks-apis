package kw;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<com.disney.wdpro.hawkeye.domain.products.usecase.d> {
    private final j<MADispatchers> dispatchersProvider;
    private final a module;
    private final j<os.e> reporterProvider;
    private final j<com.disney.wdpro.hawkeye.domain.products.repository.e> repositoryProvider;

    private g(a aVar, j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, j<MADispatchers> jVar2, j<os.e> jVar3) {
        this.module = aVar;
        this.repositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static g a(a aVar, j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, j<MADispatchers> jVar2, j<os.e> jVar3) {
        return new g(aVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.d c(a aVar, com.disney.wdpro.hawkeye.domain.products.repository.e eVar, MADispatchers mADispatchers, os.e eVar2) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.d) i.e(aVar.f(eVar, mADispatchers, eVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.e) this.repositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (os.e) this.reporterProvider.get());
    }
}
