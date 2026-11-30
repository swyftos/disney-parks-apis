package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.LexVASApiClient;
import com.disney.wdpro.photopass.services.apiclient.LexVASApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLexVasApiClientFactory implements e<LexVASApiClient> {
    private final j<LexVASApiClientImpl> lexVASApiClientProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesLexVasApiClientFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<LexVASApiClientImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.lexVASApiClientProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLexVasApiClientFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<LexVASApiClientImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesLexVasApiClientFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static LexVASApiClient providesLexVasApiClient(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, LexVASApiClientImpl lexVASApiClientImpl) {
        return (LexVASApiClient) i.e(photoPassLibraryDaggerModule.providesLexVasApiClient(proxyFactory, lexVASApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexVASApiClient m202get() {
        return providesLexVasApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (LexVASApiClientImpl) this.lexVASApiClientProvider.get());
    }
}
