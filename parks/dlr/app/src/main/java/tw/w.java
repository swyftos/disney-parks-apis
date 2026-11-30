package tw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w implements tk0.e<com.disney.wdpro.hawkeye.domain.products.usecase.d> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final s module;
    private final tk0.j<os.e> reporterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> repositoryProvider;

    private w(s sVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.e> jVar3) {
        this.module = sVar;
        this.repositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static w a(s sVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.e> jVar, tk0.j<MADispatchers> jVar2, tk0.j<os.e> jVar3) {
        return new w(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.d c(s sVar, com.disney.wdpro.hawkeye.domain.products.repository.e eVar, MADispatchers mADispatchers, os.e eVar2) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.d) tk0.i.e(sVar.d(eVar, mADispatchers, eVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.e) this.repositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (os.e) this.reporterProvider.get());
    }
}
