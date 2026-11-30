package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesGalleryApiClientFactory implements e<GalleryApiClient> {
    private final j<GalleryApiClientImpl> galleryApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesGalleryApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<GalleryApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.galleryApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesGalleryApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<GalleryApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesGalleryApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static GalleryApiClient providesGalleryApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, GalleryApiClientImpl galleryApiClientImpl) {
        return (GalleryApiClient) i.e(photoPassLibraryDaggerModule.providesGalleryApiClient(proxyFactory, galleryApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryApiClient m195get() {
        return providesGalleryApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (GalleryApiClientImpl) this.galleryApiClientProvider.get());
    }
}
