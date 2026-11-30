package com.disney.wdpro.ma.orion.services.tipboard.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class OrionVASTipBoardApiClientImpl_Factory implements e<OrionVASTipBoardApiClientImpl> {
    private final j<ControllerConfiguration> configProvider;
    private final j<h> decoderProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<com.disney.wdpro.httpclient.j> encoderProvider;
    private final j<MAServicesEnvironment> environmentProvider;
    private final j<l> httpApiClientProvider;
    private final j<AuthInterceptorProvider> interceptorProvider;
    private final j<MAHeaderProvider> maHeaderProvider;

    private OrionVASTipBoardApiClientImpl_Factory(j<l> jVar, j<MAServicesEnvironment> jVar2, j<h> jVar3, j<com.disney.wdpro.httpclient.j> jVar4, j<DeviceTime> jVar5, j<AuthInterceptorProvider> jVar6, j<MAHeaderProvider> jVar7, j<ControllerConfiguration> jVar8) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.decoderProvider = jVar3;
        this.encoderProvider = jVar4;
        this.deviceTimeProvider = jVar5;
        this.interceptorProvider = jVar6;
        this.maHeaderProvider = jVar7;
        this.configProvider = jVar8;
    }

    public static OrionVASTipBoardApiClientImpl_Factory create(j<l> jVar, j<MAServicesEnvironment> jVar2, j<h> jVar3, j<com.disney.wdpro.httpclient.j> jVar4, j<DeviceTime> jVar5, j<AuthInterceptorProvider> jVar6, j<MAHeaderProvider> jVar7, j<ControllerConfiguration> jVar8) {
        return new OrionVASTipBoardApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionVASTipBoardApiClientImpl newInstance(l lVar, MAServicesEnvironment mAServicesEnvironment, h hVar, com.disney.wdpro.httpclient.j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, ControllerConfiguration controllerConfiguration) {
        return new OrionVASTipBoardApiClientImpl(lVar, mAServicesEnvironment, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, controllerConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVASTipBoardApiClientImpl m66get() {
        return newInstance((l) this.httpApiClientProvider.get(), (MAServicesEnvironment) this.environmentProvider.get(), (h) this.decoderProvider.get(), (com.disney.wdpro.httpclient.j) this.encoderProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.interceptorProvider.get(), (MAHeaderProvider) this.maHeaderProvider.get(), (ControllerConfiguration) this.configProvider.get());
    }
}
