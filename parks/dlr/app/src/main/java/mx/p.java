package mx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.i> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.g> hubGuestRepositoryProvider;
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final o module;

    private p(o oVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.g> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = oVar;
        this.hubGuestRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static p a(o oVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.g> jVar, tk0.j<MADispatchers> jVar2) {
        return new p(oVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.i c(o oVar, com.disney.wdpro.hawkeye.domain.guest.repository.g gVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.i) tk0.i.e(oVar.a(gVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.i get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.g) this.hubGuestRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
