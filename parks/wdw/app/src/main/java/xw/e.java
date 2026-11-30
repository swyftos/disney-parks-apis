package xw;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<com.disney.wdpro.hawkeye.domain.media.a> {
    private final j<MADispatchers> maDispatchersProvider;
    private final a module;
    private final j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> productRepositoryProvider;
    private final j<bt.c> reporterProvider;

    private e(a aVar, j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> jVar, j<MADispatchers> jVar2, j<bt.c> jVar3) {
        this.module = aVar;
        this.productRepositoryProvider = jVar;
        this.maDispatchersProvider = jVar2;
        this.reporterProvider = jVar3;
    }

    public static e a(a aVar, j<com.disney.wdpro.hawkeye.domain.guest_products.repository.a> jVar, j<MADispatchers> jVar2, j<bt.c> jVar3) {
        return new e(aVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.media.a c(a aVar, com.disney.wdpro.hawkeye.domain.guest_products.repository.a aVar2, MADispatchers mADispatchers, bt.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.media.a) i.e(aVar.d(aVar2, mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest_products.repository.a) this.productRepositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get(), (bt.c) this.reporterProvider.get());
    }
}
