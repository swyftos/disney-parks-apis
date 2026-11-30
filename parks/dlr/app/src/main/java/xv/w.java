package xv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w implements tk0.e<com.disney.wdpro.hawkeye.domain.mbp.update.b> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final s module;

    private w(s sVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        this.module = sVar;
        this.dispatchersProvider = jVar;
        this.headlessApiProvider = jVar2;
    }

    public static w a(s sVar, tk0.j<MADispatchers> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2) {
        return new w(sVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.b c(s sVar, MADispatchers mADispatchers, com.disney.wdpro.hawkeye.headless.api.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.b) tk0.i.e(sVar.d(mADispatchers, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.b get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get());
    }
}
