package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class ExtensionApiClientImpl_Factory implements e<ExtensionApiClientImpl> {
    private final j<x> oauthApiClientProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private ExtensionApiClientImpl_Factory(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3, j<PhotoPassServicesConfig> jVar4) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.oauthManagerProvider = jVar3;
        this.servicesConfigProvider = jVar4;
    }

    public static ExtensionApiClientImpl_Factory create(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3, j<PhotoPassServicesConfig> jVar4) {
        return new ExtensionApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ExtensionApiClientImpl newInstance(x xVar, PhotoPassURLProvider photoPassURLProvider, AuthenticationManager authenticationManager, PhotoPassServicesConfig photoPassServicesConfig) {
        return new ExtensionApiClientImpl(xVar, photoPassURLProvider, authenticationManager, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionApiClientImpl m175get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}
