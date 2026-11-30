package sx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.domain.guest_products.usecase.a> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> guestProductRepositoryProvider;
    private final a module;

    private f(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = aVar;
        this.guestProductRepositoryProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static f a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.guest_products.repository.d> jVar, tk0.j<MADispatchers> jVar2) {
        return new f(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.guest_products.usecase.a c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.guest_products.usecase.a) tk0.i.e(aVar.e(dVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest_products.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.d) this.guestProductRepositoryProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
