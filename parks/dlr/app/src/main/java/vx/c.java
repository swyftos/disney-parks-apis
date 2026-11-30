package vx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.a> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.e> guestProductRepositoryProvider;
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final a module;

    private c(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.e> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.guestProductRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static c a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.e> jVar, tk0.j<MADispatchers> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.a c(a aVar, com.disney.wdpro.hawkeye.domain.guest.repository.e eVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.a) tk0.i.e(aVar.b(eVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.e) this.guestProductRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
