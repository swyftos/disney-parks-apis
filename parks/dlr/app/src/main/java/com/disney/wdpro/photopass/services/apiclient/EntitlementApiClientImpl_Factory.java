package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class EntitlementApiClientImpl_Factory implements e<EntitlementApiClientImpl> {
    private final j<PhotoPassFormatHelper> formatHelperProvider;
    private final j<y> oauthApiClientProvider;
    private final j<f> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private EntitlementApiClientImpl_Factory(j<y> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassURLProvider> jVar3, j<f> jVar4, j<PhotoPassFormatHelper> jVar5) {
        this.oauthApiClientProvider = jVar;
        this.servicesConfigProvider = jVar2;
        this.urlProvider = jVar3;
        this.oauthManagerProvider = jVar4;
        this.formatHelperProvider = jVar5;
    }

    public static EntitlementApiClientImpl_Factory create(j<y> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassURLProvider> jVar3, j<f> jVar4, j<PhotoPassFormatHelper> jVar5) {
        return new EntitlementApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static EntitlementApiClientImpl newInstance(y yVar, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassURLProvider photoPassURLProvider, f fVar, PhotoPassFormatHelper photoPassFormatHelper) {
        return new EntitlementApiClientImpl(yVar, photoPassServicesConfig, photoPassURLProvider, fVar, photoPassFormatHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementApiClientImpl m17get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (f) this.oauthManagerProvider.get(), (PhotoPassFormatHelper) this.formatHelperProvider.get());
    }
}
