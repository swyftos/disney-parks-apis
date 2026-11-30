package kv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<com.disney.wdpro.hawkeye.domain.products.usecase.a> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final p module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> repositoryHawkeyeProvider;

    private q(p pVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = pVar;
        this.repositoryHawkeyeProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static q a(p pVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, tk0.j<MADispatchers> jVar2) {
        return new q(pVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.a c(p pVar, com.disney.wdpro.hawkeye.domain.products.repository.b bVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.a) tk0.i.e(pVar.a(bVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.b) this.repositoryHawkeyeProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
