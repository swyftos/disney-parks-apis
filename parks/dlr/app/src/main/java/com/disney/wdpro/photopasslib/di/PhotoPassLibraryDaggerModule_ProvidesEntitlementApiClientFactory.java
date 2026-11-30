package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient;
import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesEntitlementApiClientFactory implements e<EntitlementApiClient> {
    private final j<EntitlementApiClientImpl> entitlementApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesEntitlementApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EntitlementApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.entitlementApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesEntitlementApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EntitlementApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesEntitlementApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static EntitlementApiClient providesEntitlementApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, EntitlementApiClientImpl entitlementApiClientImpl) {
        return (EntitlementApiClient) i.e(photoPassLibraryDaggerModule.providesEntitlementApiClient(proxyFactory, entitlementApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementApiClient m190get() {
        return providesEntitlementApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (EntitlementApiClientImpl) this.entitlementApiClientProvider.get());
    }
}
