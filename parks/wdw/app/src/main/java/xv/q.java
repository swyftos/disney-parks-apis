package xv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<com.disney.wdpro.hawkeye.domain.products.usecase.a> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final p module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> repositoryHawkeyeProvider;

    private q(p pVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, jm0.j<MADispatchers> jVar2) {
        this.module = pVar;
        this.repositoryHawkeyeProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static q a(p pVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, jm0.j<MADispatchers> jVar2) {
        return new q(pVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.a c(p pVar, com.disney.wdpro.hawkeye.domain.products.repository.b bVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.a) jm0.i.e(pVar.a(bVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.b) this.repositoryHawkeyeProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
