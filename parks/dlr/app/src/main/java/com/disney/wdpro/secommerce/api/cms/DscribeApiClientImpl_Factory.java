package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class DscribeApiClientImpl_Factory implements e<DscribeApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<SpecialEventsEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private DscribeApiClientImpl_Factory(j<y> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DscribeApiClientImpl_Factory create(j<y> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3) {
        return new DscribeApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DscribeApiClientImpl newInstance(y yVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar) {
        return new DscribeApiClientImpl(yVar, specialEventsEnvironment, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DscribeApiClientImpl m0get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (SpecialEventsEnvironment) this.environmentProvider.get(), (o) this.crashHelperProvider.get());
    }
}
