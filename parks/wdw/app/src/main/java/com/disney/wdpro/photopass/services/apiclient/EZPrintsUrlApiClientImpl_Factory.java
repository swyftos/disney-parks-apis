package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class EZPrintsUrlApiClientImpl_Factory implements e<EZPrintsUrlApiClientImpl> {
    private final j<x> oauthApiClientProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private EZPrintsUrlApiClientImpl_Factory(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.oauthManagerProvider = jVar3;
    }

    public static EZPrintsUrlApiClientImpl_Factory create(j<x> jVar, j<PhotoPassURLProvider> jVar2, j<AuthenticationManager> jVar3) {
        return new EZPrintsUrlApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static EZPrintsUrlApiClientImpl newInstance(x xVar, PhotoPassURLProvider photoPassURLProvider, AuthenticationManager authenticationManager) {
        return new EZPrintsUrlApiClientImpl(xVar, photoPassURLProvider, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlApiClientImpl m169get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get());
    }
}
