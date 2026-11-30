package com.disney.wdpro.ma.orion.services.di;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.orion.services.client.OrionVASApiClient;
import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class OrionServicesModule_ProvidesOrionVASApiClientFactory implements e<OrionVASApiClient> {
    private final j<AuthInterceptorProvider> authInterceptorProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<OrionEnvironment> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<l> httpApiClientProvider;
    private final OrionServicesModule module;

    private OrionServicesModule_ProvidesOrionVASApiClientFactory(OrionServicesModule orionServicesModule, j<l> jVar, j<OrionEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        this.module = orionServicesModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.headerProvider = jVar5;
    }

    public static OrionServicesModule_ProvidesOrionVASApiClientFactory create(OrionServicesModule orionServicesModule, j<l> jVar, j<OrionEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        return new OrionServicesModule_ProvidesOrionVASApiClientFactory(orionServicesModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionVASApiClient providesOrionVASApiClient(OrionServicesModule orionServicesModule, l lVar, OrionEnvironment orionEnvironment, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider) {
        return (OrionVASApiClient) i.e(orionServicesModule.providesOrionVASApiClient(lVar, orionEnvironment, deviceTime, authInterceptorProvider, mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVASApiClient m15get() {
        return providesOrionVASApiClient(this.module, (l) this.httpApiClientProvider.get(), (OrionEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.authInterceptorProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
