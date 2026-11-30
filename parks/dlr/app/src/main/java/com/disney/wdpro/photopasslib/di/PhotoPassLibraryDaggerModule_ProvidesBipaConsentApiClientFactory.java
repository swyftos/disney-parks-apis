package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.arplus.ARPlusBipaConsentApiClient;
import com.disney.wdpro.photopass.services.apiclient.arplus.ARPlusBipaConsentApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesBipaConsentApiClientFactory implements e<ARPlusBipaConsentApiClient> {
    private final j<ARPlusBipaConsentApiClientImpl> arPlusBipaConsentApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesBipaConsentApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ARPlusBipaConsentApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.arPlusBipaConsentApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesBipaConsentApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ARPlusBipaConsentApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesBipaConsentApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static ARPlusBipaConsentApiClient providesBipaConsentApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, ARPlusBipaConsentApiClientImpl aRPlusBipaConsentApiClientImpl) {
        return (ARPlusBipaConsentApiClient) i.e(photoPassLibraryDaggerModule.providesBipaConsentApiClient(proxyFactory, aRPlusBipaConsentApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusBipaConsentApiClient m182get() {
        return providesBipaConsentApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ARPlusBipaConsentApiClientImpl) this.arPlusBipaConsentApiClientProvider.get());
    }
}
