package com.disney.wdpro.photopasslib.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotoPassDeepLinksFactory implements e<c0> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;

    private PhotoPassLibraryDaggerModule_ProvidePhotoPassDeepLinksFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassSecretConfig> jVar3, j<RemoteConfiguration> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5) {
        this.module = photoPassLibraryDaggerModule;
        this.contextProvider = jVar;
        this.servicesConfigProvider = jVar2;
        this.photoPassSecretConfigProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotoPassDeepLinksFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassSecretConfig> jVar3, j<RemoteConfiguration> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotoPassDeepLinksFactory(photoPassLibraryDaggerModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static c0 providePhotoPassDeepLinks(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassSecretConfig photoPassSecretConfig, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return (c0) i.e(photoPassLibraryDaggerModule.providePhotoPassDeepLinks(context, photoPassServicesConfig, photoPassSecretConfig, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m163get() {
        return providePhotoPassDeepLinks(this.module, (Context) this.contextProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
