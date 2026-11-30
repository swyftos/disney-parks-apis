package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManager;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesPhotoPassServicesAnalyticsManagerFactory implements e<PhotoPassServicesAnalyticsManager> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<PhotoPassServicesAnalyticsManagerImpl> servicesAnalyticsManagerProvider;

    private PhotoPassLibraryDaggerModule_ProvidesPhotoPassServicesAnalyticsManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassServicesAnalyticsManagerImpl> jVar, j<ProxyFactory> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.servicesAnalyticsManagerProvider = jVar;
        this.proxyFactoryProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesPhotoPassServicesAnalyticsManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassServicesAnalyticsManagerImpl> jVar, j<ProxyFactory> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesPhotoPassServicesAnalyticsManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static PhotoPassServicesAnalyticsManager providesPhotoPassServicesAnalyticsManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotoPassServicesAnalyticsManagerImpl photoPassServicesAnalyticsManagerImpl, ProxyFactory proxyFactory) {
        return (PhotoPassServicesAnalyticsManager) i.e(photoPassLibraryDaggerModule.providesPhotoPassServicesAnalyticsManager(photoPassServicesAnalyticsManagerImpl, proxyFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassServicesAnalyticsManager m207get() {
        return providesPhotoPassServicesAnalyticsManager(this.module, (PhotoPassServicesAnalyticsManagerImpl) this.servicesAnalyticsManagerProvider.get(), (ProxyFactory) this.proxyFactoryProvider.get());
    }
}
