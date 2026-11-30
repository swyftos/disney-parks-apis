package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallApiClientFactory implements e<PreviewWallApiClient> {
    private final j<PreviewWallApiClientImpl> attractionPreviewWallApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<PreviewWallApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.attractionPreviewWallApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<PreviewWallApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static PreviewWallApiClient providesAttractionPreviewWallApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, PreviewWallApiClientImpl previewWallApiClientImpl) {
        return (PreviewWallApiClient) i.e(photoPassLibraryDaggerModule.providesAttractionPreviewWallApiClient(proxyFactory, previewWallApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreviewWallApiClient m180get() {
        return providesAttractionPreviewWallApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PreviewWallApiClientImpl) this.attractionPreviewWallApiClientProvider.get());
    }
}
