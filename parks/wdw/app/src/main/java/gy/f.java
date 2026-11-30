package gy;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<com.disney.wdpro.hawkeye.domain.guest_products.usecase.a> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> guestProductRepositoryProvider;
    private final a module;

    private f(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, jm0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.guestProductRepositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static f a(a aVar, jm0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, jm0.j<MADispatchers> jVar2) {
        return new f(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.usecase.a c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.usecase.a) jm0.i.e(aVar.e(dVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.d) this.guestProductRepositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
