package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesGalleryManagerFactory implements e<GalleryManager> {
    private final j<GalleryManagerImpl> galleryManagerProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesGalleryManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<GalleryManagerImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.galleryManagerProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesGalleryManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<GalleryManagerImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesGalleryManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static GalleryManager providesGalleryManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, GalleryManagerImpl galleryManagerImpl) {
        return (GalleryManager) i.e(photoPassLibraryDaggerModule.providesGalleryManager(proxyFactory, galleryManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryManager m198get() {
        return providesGalleryManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (GalleryManagerImpl) this.galleryManagerProvider.get());
    }
}
