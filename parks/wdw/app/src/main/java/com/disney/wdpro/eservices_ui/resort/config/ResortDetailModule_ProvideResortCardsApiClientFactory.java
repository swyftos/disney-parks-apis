package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortCardsApiClientFactory implements e<ResortCardsApiClient> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortCardsApiClientImpl> resortCardsApiClientProvider;

    private ResortDetailModule_ProvideResortCardsApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortCardsApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.resortCardsApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideResortCardsApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortCardsApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideResortCardsApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static ResortCardsApiClient provideResortCardsApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, ResortCardsApiClientImpl resortCardsApiClientImpl) {
        return (ResortCardsApiClient) i.e(resortDetailModule.provideResortCardsApiClient(proxyFactory, resortCardsApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardsApiClient m302get() {
        return provideResortCardsApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortCardsApiClientImpl) this.resortCardsApiClientProvider.get());
    }
}
