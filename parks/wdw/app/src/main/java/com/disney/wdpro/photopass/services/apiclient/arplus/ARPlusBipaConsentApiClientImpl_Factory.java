package com.disney.wdpro.photopass.services.apiclient.arplus;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class ARPlusBipaConsentApiClientImpl_Factory implements e<ARPlusBipaConsentApiClientImpl> {
    private final j<x> oauthApiClientProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private ARPlusBipaConsentApiClientImpl_Factory(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3, j<PhotoPassServicesConfig> jVar4) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.oauthManagerProvider = jVar3;
        this.servicesConfigProvider = jVar4;
    }

    public static ARPlusBipaConsentApiClientImpl_Factory create(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3, j<PhotoPassServicesConfig> jVar4) {
        return new ARPlusBipaConsentApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ARPlusBipaConsentApiClientImpl newInstance(x xVar, PhotoPassURLProvider photoPassURLProvider, AuthenticationManager authenticationManager, PhotoPassServicesConfig photoPassServicesConfig) {
        return new ARPlusBipaConsentApiClientImpl(xVar, photoPassURLProvider, authenticationManager, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusBipaConsentApiClientImpl m187get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}
