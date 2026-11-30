package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodingApiClientFactory implements e<SelfEncodingApiClient> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SelfEncodingApiClientImpl> selfEncodingApiClientProvider;

    private ResortDetailModule_ProvideSelfEncodingApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodingApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.selfEncodingApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideSelfEncodingApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodingApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideSelfEncodingApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static SelfEncodingApiClient provideSelfEncodingApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, SelfEncodingApiClientImpl selfEncodingApiClientImpl) {
        return (SelfEncodingApiClient) i.e(resortDetailModule.provideSelfEncodingApiClient(proxyFactory, selfEncodingApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodingApiClient m313get() {
        return provideSelfEncodingApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SelfEncodingApiClientImpl) this.selfEncodingApiClientProvider.get());
    }
}
