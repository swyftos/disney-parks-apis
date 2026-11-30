package gx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements jm0.e<com.disney.wdpro.hawkeye.domain.products.usecase.d> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final s module;
    private final jm0.j<bt.f> reporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> repositoryProvider;

    private w(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, jm0.j<MADispatchers> jVar2, jm0.j<bt.f> jVar3) {
        this.module = sVar;
        this.repositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static w a(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, jm0.j<MADispatchers> jVar2, jm0.j<bt.f> jVar3) {
        return new w(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.d c(s sVar, com.disney.wdpro.hawkeye.domain.products.repository.e eVar, MADispatchers mADispatchers, bt.f fVar) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.d) jm0.i.e(sVar.d(eVar, mADispatchers, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.e) this.repositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (bt.f) this.reporterProvider.get());
    }
}
