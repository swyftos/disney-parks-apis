package gy;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<com.disney.wdpro.hawkeye.domain.guest_products.usecase.c> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> guestProductRepositoryProvider;
    private final jm0.j<MADispatchers> maDispatchersProvider;
    private final a module;

    private b(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, jm0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.guestProductRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static b a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, jm0.j<MADispatchers> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.usecase.c c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.usecase.c) jm0.i.e(aVar.a(dVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.usecase.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.d) this.guestProductRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
