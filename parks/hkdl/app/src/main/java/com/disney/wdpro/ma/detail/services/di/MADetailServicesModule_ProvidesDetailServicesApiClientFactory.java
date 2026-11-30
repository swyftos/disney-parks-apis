package com.disney.wdpro.ma.detail.services.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailServicesModule_ProvidesDetailServicesApiClientFactory implements e<MADetailVASApiClient> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<MADetailEnvironment> environmentProvider;
    private final j<l> httpApiClientProvider;
    private final j<AuthInterceptorProvider> interceptorProvider;
    private final MADetailServicesModule module;
    private final j<n> parkAppConfigurationProvider;

    private MADetailServicesModule_ProvidesDetailServicesApiClientFactory(MADetailServicesModule mADetailServicesModule, j<l> jVar, j<MADetailEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<AuthenticationManager> jVar5, j<n> jVar6) {
        this.module = mADetailServicesModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.interceptorProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
    }

    public static MADetailServicesModule_ProvidesDetailServicesApiClientFactory create(MADetailServicesModule mADetailServicesModule, j<l> jVar, j<MADetailEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<AuthenticationManager> jVar5, j<n> jVar6) {
        return new MADetailServicesModule_ProvidesDetailServicesApiClientFactory(mADetailServicesModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MADetailVASApiClient providesDetailServicesApiClient(MADetailServicesModule mADetailServicesModule, l lVar, MADetailEnvironment mADetailEnvironment, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, AuthenticationManager authenticationManager, n nVar) {
        return (MADetailVASApiClient) i.e(mADetailServicesModule.providesDetailServicesApiClient(lVar, mADetailEnvironment, deviceTime, authInterceptorProvider, authenticationManager, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailVASApiClient m35get() {
        return providesDetailServicesApiClient(this.module, (l) this.httpApiClientProvider.get(), (MADetailEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.interceptorProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
