package iv;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<com.disney.wdpro.hawkeye.domain.products.usecase.a> {
    private final j<MADispatchers> dispatchersProvider;
    private final b module;
    private final j<com.disney.wdpro.hawkeye.domain.products.repository.b> repositoryHawkeyeProvider;

    private d(b bVar, j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, j<MADispatchers> jVar2) {
        this.module = bVar;
        this.repositoryHawkeyeProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static d a(b bVar, j<com.disney.wdpro.hawkeye.domain.products.repository.b> jVar, j<MADispatchers> jVar2) {
        return new d(bVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.products.usecase.a c(b bVar, com.disney.wdpro.hawkeye.domain.products.repository.b bVar2, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.products.usecase.a) i.e(bVar.b(bVar2, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.products.usecase.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.products.repository.b) this.repositoryHawkeyeProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
