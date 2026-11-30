package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class LexVASApiClientImpl_Factory implements e<LexVASApiClientImpl> {
    private final j<x> oauthApiClientProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private LexVASApiClientImpl_Factory(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.servicesConfigProvider = jVar3;
    }

    public static LexVASApiClientImpl_Factory create(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<PhotoPassServicesConfig> jVar3) {
        return new LexVASApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LexVASApiClientImpl newInstance(x xVar, PhotoPassURLProvider photoPassURLProvider, PhotoPassServicesConfig photoPassServicesConfig) {
        return new LexVASApiClientImpl(xVar, photoPassURLProvider, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexVASApiClientImpl m181get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}
