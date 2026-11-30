package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements tk0.e<a> {
    private final j<o> crashHelperProvider;
    private final j<MADispatchers> dispatchersProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;

    private b(j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<MADispatchers> jVar2, j<o> jVar3) {
        this.headlessApiProvider = jVar;
        this.dispatchersProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static b a(j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<MADispatchers> jVar2, j<o> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.hawkeye.headless.api.c cVar, MADispatchers mADispatchers, o oVar) {
        return new a(cVar, mADispatchers, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (o) this.crashHelperProvider.get());
    }
}
