package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class EntitlementApiClientImpl_Factory implements e<EntitlementApiClientImpl> {
    private final j<PhotoPassFormatHelper> formatHelperProvider;
    private final j<x> oauthApiClientProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private EntitlementApiClientImpl_Factory(j<x> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassURLProvider> jVar3, j<AuthenticationManager> jVar4, j<PhotoPassFormatHelper> jVar5) {
        this.oauthApiClientProvider = jVar;
        this.servicesConfigProvider = jVar2;
        this.urlProvider = jVar3;
        this.oauthManagerProvider = jVar4;
        this.formatHelperProvider = jVar5;
    }

    public static EntitlementApiClientImpl_Factory create(j<x> jVar, j<PhotoPassServicesConfig> jVar2, j<PhotoPassURLProvider> jVar3, j<AuthenticationManager> jVar4, j<PhotoPassFormatHelper> jVar5) {
        return new EntitlementApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static EntitlementApiClientImpl newInstance(x xVar, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassURLProvider photoPassURLProvider, AuthenticationManager authenticationManager, PhotoPassFormatHelper photoPassFormatHelper) {
        return new EntitlementApiClientImpl(xVar, photoPassServicesConfig, photoPassURLProvider, authenticationManager, photoPassFormatHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementApiClientImpl m172get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get(), (PhotoPassFormatHelper) this.formatHelperProvider.get());
    }
}
