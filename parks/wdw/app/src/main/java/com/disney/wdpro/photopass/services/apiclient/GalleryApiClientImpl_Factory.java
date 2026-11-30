package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class GalleryApiClientImpl_Factory implements e<GalleryApiClientImpl> {
    private final j<PhotoPassFormatHelper> formatHelperProvider;
    private final j<x> oauthApiClientProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> ppServicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private GalleryApiClientImpl_Factory(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3, j<AuthenticationManager> jVar4, j<PhotoPassFormatHelper> jVar5) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.ppServicesConfigProvider = jVar3;
        this.oauthManagerProvider = jVar4;
        this.formatHelperProvider = jVar5;
    }

    public static GalleryApiClientImpl_Factory create(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3, j<AuthenticationManager> jVar4, j<PhotoPassFormatHelper> jVar5) {
        return new GalleryApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GalleryApiClientImpl newInstance(x xVar, PhotoPassURLProvider photoPassURLProvider, PhotoPassServicesConfig photoPassServicesConfig, AuthenticationManager authenticationManager, PhotoPassFormatHelper photoPassFormatHelper) {
        return new GalleryApiClientImpl(xVar, photoPassURLProvider, photoPassServicesConfig, authenticationManager, photoPassFormatHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryApiClientImpl m178get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (PhotoPassServicesConfig) this.ppServicesConfigProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get(), (PhotoPassFormatHelper) this.formatHelperProvider.get());
    }
}
