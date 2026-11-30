package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class LexVASApiClientImpl_Factory implements e<LexVASApiClientImpl> {
    private final j<y> oauthApiClientProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private LexVASApiClientImpl_Factory(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.servicesConfigProvider = jVar3;
    }

    public static LexVASApiClientImpl_Factory create(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3) {
        return new LexVASApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LexVASApiClientImpl newInstance(y yVar, PhotoPassURLProvider photoPassURLProvider, PhotoPassServicesConfig photoPassServicesConfig) {
        return new LexVASApiClientImpl(yVar, photoPassURLProvider, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexVASApiClientImpl m26get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}
