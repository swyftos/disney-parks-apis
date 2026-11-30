package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class GalleryApiClientImpl_Factory implements e<GalleryApiClientImpl> {
    private final j<PhotoPassFormatHelper> formatHelperProvider;
    private final j<y> oauthApiClientProvider;
    private final j<f> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> ppServicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private GalleryApiClientImpl_Factory(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3, j<f> jVar4, j<PhotoPassFormatHelper> jVar5) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.ppServicesConfigProvider = jVar3;
        this.oauthManagerProvider = jVar4;
        this.formatHelperProvider = jVar5;
    }

    public static GalleryApiClientImpl_Factory create(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3, j<f> jVar4, j<PhotoPassFormatHelper> jVar5) {
        return new GalleryApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GalleryApiClientImpl newInstance(y yVar, PhotoPassURLProvider photoPassURLProvider, PhotoPassServicesConfig photoPassServicesConfig, f fVar, PhotoPassFormatHelper photoPassFormatHelper) {
        return new GalleryApiClientImpl(yVar, photoPassURLProvider, photoPassServicesConfig, fVar, photoPassFormatHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryApiClientImpl m23get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (PhotoPassServicesConfig) this.ppServicesConfigProvider.get(), (f) this.oauthManagerProvider.get(), (PhotoPassFormatHelper) this.formatHelperProvider.get());
    }
}
