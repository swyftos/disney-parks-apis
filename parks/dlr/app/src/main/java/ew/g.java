package ew;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.g> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.f> guestRepositoryProvider;
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final d module;

    private g(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.f> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = dVar;
        this.guestRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static g a(d dVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest.repository.f> jVar, tk0.j<MADispatchers> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.g c(d dVar, com.disney.wdpro.hawkeye.domain.guest.repository.f fVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.g) tk0.i.e(dVar.c(fVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.g get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.repository.f) this.guestRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
