package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClient;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesArPlusConsentEntitlementApiClientFactory implements e<ArPlusConsentEntitlementApiClient> {
    private final j<ArPlusConsentEntitlementApiClientImpl> arPlusConsentEntitlementApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesArPlusConsentEntitlementApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ArPlusConsentEntitlementApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.arPlusConsentEntitlementApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesArPlusConsentEntitlementApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ArPlusConsentEntitlementApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesArPlusConsentEntitlementApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static ArPlusConsentEntitlementApiClient providesArPlusConsentEntitlementApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, ArPlusConsentEntitlementApiClientImpl arPlusConsentEntitlementApiClientImpl) {
        return (ArPlusConsentEntitlementApiClient) i.e(photoPassLibraryDaggerModule.providesArPlusConsentEntitlementApiClient(proxyFactory, arPlusConsentEntitlementApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArPlusConsentEntitlementApiClient m179get() {
        return providesArPlusConsentEntitlementApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ArPlusConsentEntitlementApiClientImpl) this.arPlusConsentEntitlementApiClientProvider.get());
    }
}
