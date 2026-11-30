package qy;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<com.disney.wdpro.hawkeye.domain.mbp.update.b> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final p module;

    private r(p pVar, jm0.j<MADispatchers> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        this.module = pVar;
        this.dispatchersProvider = jVar;
        this.headlessApiProvider = jVar2;
    }

    public static r a(p pVar, jm0.j<MADispatchers> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        return new r(pVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.b c(p pVar, MADispatchers mADispatchers, com.disney.wdpro.hawkeye.headless.api.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.b) jm0.i.e(pVar.b(mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.b get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get());
    }
}
