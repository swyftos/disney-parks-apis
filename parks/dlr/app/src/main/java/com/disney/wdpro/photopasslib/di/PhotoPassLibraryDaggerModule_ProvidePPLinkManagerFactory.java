package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePPLinkManagerFactory implements e<PhotoPassLinkManager> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassLinkManagerImpl> photoPassLinkManagerImplProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidePPLinkManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<PhotoPassLinkManagerImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.photoPassLinkManagerImplProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePPLinkManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<PhotoPassLinkManagerImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidePPLinkManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static PhotoPassLinkManager providePPLinkManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, PhotoPassLinkManagerImpl photoPassLinkManagerImpl) {
        return (PhotoPassLinkManager) i.e(photoPassLibraryDaggerModule.providePPLinkManager(proxyFactory, photoPassLinkManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassLinkManager m162get() {
        return providePPLinkManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PhotoPassLinkManagerImpl) this.photoPassLinkManagerImplProvider.get());
    }
}
