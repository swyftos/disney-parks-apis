package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class AssociationApiClientImpl_Factory implements e<AssociationApiClientImpl> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<PhotoPassServicesConfig> configProvider;
    private final j<x> httpApiClientProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private AssociationApiClientImpl_Factory(j<x> jVar, j<AuthenticationManager> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassURLProvider> jVar4) {
        this.httpApiClientProvider = jVar;
        this.authManagerProvider = jVar2;
        this.configProvider = jVar3;
        this.urlProvider = jVar4;
    }

    public static AssociationApiClientImpl_Factory create(j<x> jVar, j<AuthenticationManager> jVar2, j<PhotoPassServicesConfig> jVar3, j<PhotoPassURLProvider> jVar4) {
        return new AssociationApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static AssociationApiClientImpl newInstance(x xVar, AuthenticationManager authenticationManager, PhotoPassServicesConfig photoPassServicesConfig, PhotoPassURLProvider photoPassURLProvider) {
        return new AssociationApiClientImpl(xVar, authenticationManager, photoPassServicesConfig, photoPassURLProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssociationApiClientImpl m168get() {
        return newInstance((x) this.httpApiClientProvider.get(), (AuthenticationManager) this.authManagerProvider.get(), (PhotoPassServicesConfig) this.configProvider.get(), (PhotoPassURLProvider) this.urlProvider.get());
    }
}
