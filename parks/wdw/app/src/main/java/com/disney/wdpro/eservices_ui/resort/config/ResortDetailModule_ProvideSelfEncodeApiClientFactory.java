package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodeApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodeApiClientFactory implements e<SelfEncodeApiClient> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SelfEncodeApiClientImpl> selfEncodeApiClientProvider;

    private ResortDetailModule_ProvideSelfEncodeApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodeApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.selfEncodeApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideSelfEncodeApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodeApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideSelfEncodeApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static SelfEncodeApiClient provideSelfEncodeApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, SelfEncodeApiClientImpl selfEncodeApiClientImpl) {
        return (SelfEncodeApiClient) i.e(resortDetailModule.provideSelfEncodeApiClient(proxyFactory, selfEncodeApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodeApiClient m310get() {
        return provideSelfEncodeApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SelfEncodeApiClientImpl) this.selfEncodeApiClientProvider.get());
    }
}
