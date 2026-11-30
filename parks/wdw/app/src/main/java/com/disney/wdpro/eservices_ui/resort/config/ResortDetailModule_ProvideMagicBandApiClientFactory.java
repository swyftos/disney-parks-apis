package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.MagicBandApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideMagicBandApiClientFactory implements e<MagicBandApiClient> {
    private final j<MagicBandApiClientImpl> magicBandApiClientProvider;
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideMagicBandApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<MagicBandApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.magicBandApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideMagicBandApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<MagicBandApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideMagicBandApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static MagicBandApiClient provideMagicBandApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, MagicBandApiClientImpl magicBandApiClientImpl) {
        return (MagicBandApiClient) i.e(resortDetailModule.provideMagicBandApiClient(proxyFactory, magicBandApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandApiClient m293get() {
        return provideMagicBandApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MagicBandApiClientImpl) this.magicBandApiClientProvider.get());
    }
}
