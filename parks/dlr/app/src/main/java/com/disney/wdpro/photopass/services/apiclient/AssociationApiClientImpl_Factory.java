package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class AssociationApiClientImpl_Factory implements e<AssociationApiClientImpl> {
    private final j<f> authManagerProvider;
    private final j<PhotoPassServicesConfig> configProvider;
    private final j<y> httpApiClientProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private AssociationApiClientImpl_Factory(j<y> jVar, j<f> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassURLProvider> jVar4) {
        this.httpApiClientProvider = jVar;
        this.authManagerProvider = jVar2;
        this.configProvider = jVar3;
        this.urlProvider = jVar4;
    }

    public static AssociationApiClientImpl_Factory create(j<y> jVar, j<f> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassURLProvider> jVar4) {
        return new AssociationApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static AssociationApiClientImpl newInstance(y yVar, f fVar, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassURLProvider photoPassURLProvider) {
        return new AssociationApiClientImpl(yVar, fVar, photoPassServicesConfig, photoPassURLProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssociationApiClientImpl m13get() {
        return newInstance((y) this.httpApiClientProvider.get(), (f) this.authManagerProvider.get(), (PhotoPassServicesConfig) this.configProvider.get(), (PhotoPassURLProvider) this.urlProvider.get());
    }
}
