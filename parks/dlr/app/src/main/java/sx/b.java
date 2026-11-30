package sx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.usecase.c> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> guestProductRepositoryProvider;
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final a module;

    private b(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.guestProductRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
    }

    public static b a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, tk0.j<MADispatchers> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.usecase.c c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.usecase.c) tk0.i.e(aVar.a(dVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.usecase.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.d) this.guestProductRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
