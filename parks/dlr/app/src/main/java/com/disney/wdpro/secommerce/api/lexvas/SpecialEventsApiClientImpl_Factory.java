package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsApiClientImpl_Factory implements e<SpecialEventsApiClientImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<SpecialEventsEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private SpecialEventsApiClientImpl_Factory(j<y> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static SpecialEventsApiClientImpl_Factory create(j<y> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5) {
        return new SpecialEventsApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static SpecialEventsApiClientImpl newInstance(y yVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar, RemoteConfiguration remoteConfiguration, a aVar) {
        return new SpecialEventsApiClientImpl(yVar, specialEventsEnvironment, oVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsApiClientImpl m3get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (SpecialEventsEnvironment) this.environmentProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
