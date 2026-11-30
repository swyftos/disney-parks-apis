package xw;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<com.disney.wdpro.hawkeye.domain.products.usecase.d> {
    private final j<MADispatchers> dispatchersProvider;
    private final a module;
    private final j<bt.f> reporterProvider;
    private final j<com.disney.wdpro.hawkeye.domain.products.repository.e> repositoryProvider;

    private g(a aVar, j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, j<MADispatchers> jVar2, j<bt.f> jVar3) {
        this.module = aVar;
        this.repositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static g a(a aVar, j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, j<MADispatchers> jVar2, j<bt.f> jVar3) {
        return new g(aVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.d c(a aVar, com.disney.wdpro.hawkeye.domain.products.repository.e eVar, MADispatchers mADispatchers, bt.f fVar) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.d) i.e(aVar.f(eVar, mADispatchers, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.e) this.repositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (bt.f) this.reporterProvider.get());
    }
}
