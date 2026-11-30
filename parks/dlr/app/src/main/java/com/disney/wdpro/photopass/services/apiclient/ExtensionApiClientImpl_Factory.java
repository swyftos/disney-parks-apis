package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class ExtensionApiClientImpl_Factory implements e<ExtensionApiClientImpl> {
    private final j<y> oauthApiClientProvider;
    private final j<f> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private ExtensionApiClientImpl_Factory(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<f> jVar3, j<PhotoPassServicesConfig> jVar4) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.oauthManagerProvider = jVar3;
        this.servicesConfigProvider = jVar4;
    }

    public static ExtensionApiClientImpl_Factory create(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<f> jVar3, j<PhotoPassServicesConfig> jVar4) {
        return new ExtensionApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ExtensionApiClientImpl newInstance(y yVar, PhotoPassURLProvider photoPassURLProvider, f fVar, PhotoPassServicesConfig photoPassServicesConfig) {
        return new ExtensionApiClientImpl(yVar, photoPassURLProvider, fVar, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionApiClientImpl m20get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (f) this.oauthManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}
