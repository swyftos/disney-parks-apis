package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.business.DTRApiClient;
import com.disney.wdpro.eservices_ui.resort.business.DTRApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideDTRApiClientFactory implements e<DTRApiClient> {
    private final j<DTRApiClientImpl> dtrApiClientProvider;
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideDTRApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<DTRApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.dtrApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideDTRApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<DTRApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideDTRApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static DTRApiClient provideDTRApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, DTRApiClientImpl dTRApiClientImpl) {
        return (DTRApiClient) i.e(resortDetailModule.provideDTRApiClient(proxyFactory, dTRApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DTRApiClient m286get() {
        return provideDTRApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DTRApiClientImpl) this.dtrApiClientProvider.get());
    }
}
