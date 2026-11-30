package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClient;
import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClientImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlApiClientFactory implements e<EZPrintsUrlApiClient> {
    private final j<EZPrintsUrlApiClientImpl> ezPrintsUrlApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EZPrintsUrlApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.ezPrintsUrlApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EZPrintsUrlApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesEZPrintsUrlApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static EZPrintsUrlApiClient providesEZPrintsUrlApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, EZPrintsUrlApiClientImpl eZPrintsUrlApiClientImpl) {
        return (EZPrintsUrlApiClient) i.e(photoPassLibraryDaggerModule.providesEZPrintsUrlApiClient(proxyFactory, eZPrintsUrlApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlApiClient m188get() {
        return providesEZPrintsUrlApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (EZPrintsUrlApiClientImpl) this.ezPrintsUrlApiClientProvider.get());
    }
}
