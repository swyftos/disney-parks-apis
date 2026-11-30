package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideResortKeyApiClientFactory implements e<ResortKeyApiClient> {
    private final ResortKeyModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortKeyApiClientImpl> resortKeyApiApiClientImplProvider;

    private ResortKeyModule_ProvideResortKeyApiClientFactory(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<ResortKeyApiClientImpl> jVar2) {
        this.module = resortKeyModule;
        this.proxyFactoryProvider = jVar;
        this.resortKeyApiApiClientImplProvider = jVar2;
    }

    public static ResortKeyModule_ProvideResortKeyApiClientFactory create(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<ResortKeyApiClientImpl> jVar2) {
        return new ResortKeyModule_ProvideResortKeyApiClientFactory(resortKeyModule, jVar, jVar2);
    }

    public static ResortKeyApiClient provideResortKeyApiClient(ResortKeyModule resortKeyModule, ProxyFactory proxyFactory, ResortKeyApiClientImpl resortKeyApiClientImpl) {
        return (ResortKeyApiClient) i.e(resortKeyModule.provideResortKeyApiClient(proxyFactory, resortKeyApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyApiClient m61get() {
        return provideResortKeyApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortKeyApiClientImpl) this.resortKeyApiApiClientImplProvider.get());
    }
}
