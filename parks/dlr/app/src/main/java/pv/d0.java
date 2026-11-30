package pv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d0 implements tk0.e<com.disney.wdpro.hawkeye.domain.mbp.update.b> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final x module;

    private d0(x xVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, tk0.j<MADispatchers> jVar2) {
        this.module = xVar;
        this.headlessApiProvider = jVar;
        this.dispatchersProvider = jVar2;
    }

    public static d0 a(x xVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar, tk0.j<MADispatchers> jVar2) {
        return new d0(xVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.b c(x xVar, com.disney.wdpro.hawkeye.headless.api.c cVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.b) tk0.i.e(xVar.f(cVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.b get() {
        return c(this.module, (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (MADispatchers) this.dispatchersProvider.get());
    }
}
