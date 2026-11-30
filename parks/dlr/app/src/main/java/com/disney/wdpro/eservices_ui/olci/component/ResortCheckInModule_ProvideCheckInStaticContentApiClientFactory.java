package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCheckInStaticContentApiClientFactory implements e<CheckInStaticContentApiClient> {
    private final j<CheckInStaticContentApiClientImpl> checkInStaticContentApiClientImplProvider;
    private final ResortCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortCheckInModule_ProvideCheckInStaticContentApiClientFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<CheckInStaticContentApiClientImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.checkInStaticContentApiClientImplProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideCheckInStaticContentApiClientFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<CheckInStaticContentApiClientImpl> jVar2) {
        return new ResortCheckInModule_ProvideCheckInStaticContentApiClientFactory(resortCheckInModule, jVar, jVar2);
    }

    public static CheckInStaticContentApiClient provideCheckInStaticContentApiClient(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, CheckInStaticContentApiClientImpl checkInStaticContentApiClientImpl) {
        return (CheckInStaticContentApiClient) i.e(resortCheckInModule.provideCheckInStaticContentApiClient(proxyFactory, checkInStaticContentApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInStaticContentApiClient m106get() {
        return provideCheckInStaticContentApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CheckInStaticContentApiClientImpl) this.checkInStaticContentApiClientImplProvider.get());
    }
}
