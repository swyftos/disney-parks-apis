package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class SpecialEventsApiClientImpl_Factory implements e<SpecialEventsApiClientImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<SpecialEventsEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private SpecialEventsApiClientImpl_Factory(j<x> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static SpecialEventsApiClientImpl_Factory create(j<x> jVar, j<SpecialEventsEnvironment> jVar2, j<o> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5) {
        return new SpecialEventsApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static SpecialEventsApiClientImpl newInstance(x xVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar, RemoteConfiguration remoteConfiguration, a aVar) {
        return new SpecialEventsApiClientImpl(xVar, specialEventsEnvironment, oVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsApiClientImpl m236get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (SpecialEventsEnvironment) this.environmentProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
