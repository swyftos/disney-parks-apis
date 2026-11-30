package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClient;
import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesExtensionApiClientFactory implements e<ExtensionApiClient> {
    private final j<ExtensionApiClientImpl> extensionApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesExtensionApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ExtensionApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.extensionApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesExtensionApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<ExtensionApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesExtensionApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static ExtensionApiClient providesExtensionApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, ExtensionApiClientImpl extensionApiClientImpl) {
        return (ExtensionApiClient) i.e(photoPassLibraryDaggerModule.providesExtensionApiClient(proxyFactory, extensionApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionApiClient m193get() {
        return providesExtensionApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ExtensionApiClientImpl) this.extensionApiClientProvider.get());
    }
}
