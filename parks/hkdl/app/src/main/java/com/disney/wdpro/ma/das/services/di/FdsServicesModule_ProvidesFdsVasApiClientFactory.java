package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class FdsServicesModule_ProvidesFdsVasApiClientFactory implements e<DasVasApiClient> {
    private final j<AuthInterceptorProvider> authInterceptorProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<FdsEnvironment> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<l> httpApiClientProvider;
    private final FdsServicesModule module;

    private FdsServicesModule_ProvidesFdsVasApiClientFactory(FdsServicesModule fdsServicesModule, j<l> jVar, j<FdsEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        this.module = fdsServicesModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.headerProvider = jVar5;
    }

    public static FdsServicesModule_ProvidesFdsVasApiClientFactory create(FdsServicesModule fdsServicesModule, j<l> jVar, j<FdsEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        return new FdsServicesModule_ProvidesFdsVasApiClientFactory(fdsServicesModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DasVasApiClient providesFdsVasApiClient(FdsServicesModule fdsServicesModule, l lVar, FdsEnvironment fdsEnvironment, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider) {
        return (DasVasApiClient) i.e(fdsServicesModule.providesFdsVasApiClient(lVar, fdsEnvironment, deviceTime, authInterceptorProvider, mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasVasApiClient m61get() {
        return providesFdsVasApiClient(this.module, (l) this.httpApiClientProvider.get(), (FdsEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.authInterceptorProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
