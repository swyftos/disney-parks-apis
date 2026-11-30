package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClient;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePPAssociationApiClientFactory implements e<AssociationApiClient> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<AssociationApiClientImpl> photoPassAssociationApiClientImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidePPAssociationApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<AssociationApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.photoPassAssociationApiClientImplProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePPAssociationApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<AssociationApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidePPAssociationApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static AssociationApiClient providePPAssociationApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, AssociationApiClientImpl associationApiClientImpl) {
        return (AssociationApiClient) i.e(photoPassLibraryDaggerModule.providePPAssociationApiClient(proxyFactory, associationApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssociationApiClient m161get() {
        return providePPAssociationApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AssociationApiClientImpl) this.photoPassAssociationApiClientImplProvider.get());
    }
}
