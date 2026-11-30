package vx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.e> {
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final a module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.b> repositoryProvider;

    private f(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.b> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.repositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static f a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.b> jVar, tk0.j<MADispatchers> jVar2) {
        return new f(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.e c(a aVar, com.disney.wdpro.hawkeye.domain.guest.repository.b bVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.e) tk0.i.e(aVar.e(bVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.e get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.b) this.repositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
