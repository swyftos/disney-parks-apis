package com.disney.wdpro.photopasslib.ui.dashboard;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassDashboardManagerImpl_Factory implements e<PhotoPassDashboardManagerImpl> {
    private final j<Context> contextProvider;
    private final j<GalleryApiClient> galleryApiClientProvider;
    private final j<PhotoPassFormatHelper> photoPassFormatHelperProvider;
    private final j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final j<PreviewWallApiClient> previewWallApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;

    private PhotoPassDashboardManagerImpl_Factory(j<GalleryApiClient> jVar, j<PreviewWallApiClient> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassFormatHelper> jVar4, j<RemoteConfiguration> jVar5, j<PhotoPassSecretConfig> jVar6, j<Context> jVar7) {
        this.galleryApiClientProvider = jVar;
        this.previewWallApiClientProvider = jVar2;
        this.servicesConfigProvider = jVar3;
        this.photoPassFormatHelperProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.photoPassSecretConfigProvider = jVar6;
        this.contextProvider = jVar7;
    }

    public static PhotoPassDashboardManagerImpl_Factory create(j<GalleryApiClient> jVar, j<PreviewWallApiClient> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassFormatHelper> jVar4, j<RemoteConfiguration> jVar5, j<PhotoPassSecretConfig> jVar6, j<Context> jVar7) {
        return new PhotoPassDashboardManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static PhotoPassDashboardManagerImpl newInstance(GalleryApiClient galleryApiClient, PreviewWallApiClient previewWallApiClient, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassFormatHelper photoPassFormatHelper, RemoteConfiguration remoteConfiguration, PhotoPassSecretConfig photoPassSecretConfig, Context context) {
        return new PhotoPassDashboardManagerImpl(galleryApiClient, previewWallApiClient, photoPassServicesConfig, photoPassFormatHelper, remoteConfiguration, photoPassSecretConfig, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassDashboardManagerImpl m428get() {
        return newInstance((GalleryApiClient) this.galleryApiClientProvider.get(), (PreviewWallApiClient) this.previewWallApiClientProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (PhotoPassFormatHelper) this.photoPassFormatHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get(), (Context) this.contextProvider.get());
    }
}
