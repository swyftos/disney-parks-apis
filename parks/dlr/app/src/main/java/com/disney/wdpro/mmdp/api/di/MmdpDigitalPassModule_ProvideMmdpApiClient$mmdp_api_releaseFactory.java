package com.disney.wdpro.mmdp.api.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.disney.wdpro.mmdp.services.MmdpApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDigitalPassModule_ProvideMmdpApiClient$mmdp_api_releaseFactory implements e<MmdpApiClient> {
    private final j<MmdpApiClientImpl> apiClientProvider;
    private final MmdpDigitalPassModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MmdpDigitalPassModule_ProvideMmdpApiClient$mmdp_api_releaseFactory(MmdpDigitalPassModule mmdpDigitalPassModule, j<ProxyFactory> jVar, j<MmdpApiClientImpl> jVar2) {
        this.module = mmdpDigitalPassModule;
        this.proxyFactoryProvider = jVar;
        this.apiClientProvider = jVar2;
    }

    public static MmdpDigitalPassModule_ProvideMmdpApiClient$mmdp_api_releaseFactory create(MmdpDigitalPassModule mmdpDigitalPassModule, j<ProxyFactory> jVar, j<MmdpApiClientImpl> jVar2) {
        return new MmdpDigitalPassModule_ProvideMmdpApiClient$mmdp_api_releaseFactory(mmdpDigitalPassModule, jVar, jVar2);
    }

    public static MmdpApiClient provideMmdpApiClient$mmdp_api_release(MmdpDigitalPassModule mmdpDigitalPassModule, ProxyFactory proxyFactory, MmdpApiClientImpl mmdpApiClientImpl) {
        return (MmdpApiClient) i.e(mmdpDigitalPassModule.provideMmdpApiClient$mmdp_api_release(proxyFactory, mmdpApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpApiClient m13get() {
        return provideMmdpApiClient$mmdp_api_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MmdpApiClientImpl) this.apiClientProvider.get());
    }
}
