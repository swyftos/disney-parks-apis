package com.disney.wdpro.ma.orion.services.tipboard.di;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import com.disney.wdpro.ma.orion.services.tipboard.environment.OrionTipBoardEnvironment;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class OrionTipBoardServicesModule_ProvidesOrionVASTipBoardApiClientFactory implements e<OrionVASTipBoardApiClient> {
    private final j<AuthInterceptorProvider> authInterceptorProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<OrionTipBoardEnvironment> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<l> httpApiClientProvider;
    private final OrionTipBoardServicesModule module;

    private OrionTipBoardServicesModule_ProvidesOrionVASTipBoardApiClientFactory(OrionTipBoardServicesModule orionTipBoardServicesModule, j<l> jVar, j<OrionTipBoardEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        this.module = orionTipBoardServicesModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.headerProvider = jVar5;
    }

    public static OrionTipBoardServicesModule_ProvidesOrionVASTipBoardApiClientFactory create(OrionTipBoardServicesModule orionTipBoardServicesModule, j<l> jVar, j<OrionTipBoardEnvironment> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        return new OrionTipBoardServicesModule_ProvidesOrionVASTipBoardApiClientFactory(orionTipBoardServicesModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionVASTipBoardApiClient providesOrionVASTipBoardApiClient(OrionTipBoardServicesModule orionTipBoardServicesModule, l lVar, OrionTipBoardEnvironment orionTipBoardEnvironment, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider) {
        return (OrionVASTipBoardApiClient) i.e(orionTipBoardServicesModule.providesOrionVASTipBoardApiClient(lVar, orionTipBoardEnvironment, deviceTime, authInterceptorProvider, mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVASTipBoardApiClient m73get() {
        return providesOrionVASTipBoardApiClient(this.module, (l) this.httpApiClientProvider.get(), (OrionTipBoardEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.authInterceptorProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
