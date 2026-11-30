package dy;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes32.dex */
public final class r implements tk0.e<com.disney.wdpro.hawkeye.domain.mbp.update.b> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final p module;

    private r(p pVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        this.module = pVar;
        this.dispatchersProvider = jVar;
        this.headlessApiProvider = jVar2;
    }

    public static r a(p pVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        return new r(pVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.b c(p pVar, MADispatchers mADispatchers, com.disney.wdpro.hawkeye.headless.api.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.b) tk0.i.e(pVar.b(mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.b get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get());
    }
}
