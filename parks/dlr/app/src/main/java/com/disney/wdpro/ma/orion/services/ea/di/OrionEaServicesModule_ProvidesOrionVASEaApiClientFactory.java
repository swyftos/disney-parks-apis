package com.disney.wdpro.ma.orion.services.ea.di;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.environment.OrionEaEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory implements e<OrionVASEaApiClient> {
    private final j<AuthInterceptorProvider> authInterceptorProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<OrionEaEnvironment> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<l> httpApiClientProvider;
    private final OrionEaServicesModule module;

    private OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory(OrionEaServicesModule orionEaServicesModule, j<l> jVar, j<OrionEaEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        this.module = orionEaServicesModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.headerProvider = jVar5;
    }

    public static OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory create(OrionEaServicesModule orionEaServicesModule, j<l> jVar, j<OrionEaEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        return new OrionEaServicesModule_ProvidesOrionVASEaApiClientFactory(orionEaServicesModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionVASEaApiClient providesOrionVASEaApiClient(OrionEaServicesModule orionEaServicesModule, l lVar, OrionEaEnvironment orionEaEnvironment, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider) {
        return (OrionVASEaApiClient) i.e(orionEaServicesModule.providesOrionVASEaApiClient(lVar, orionEaEnvironment, deviceTime, authInterceptorProvider, mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVASEaApiClient m62get() {
        return providesOrionVASEaApiClient(this.module, (l) this.httpApiClientProvider.get(), (OrionEaEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.authInterceptorProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
