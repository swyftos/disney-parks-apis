package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class EZPrintsUrlApiClientImpl_Factory implements e<EZPrintsUrlApiClientImpl> {
    private final j<y> oauthApiClientProvider;
    private final j<f> oauthManagerProvider;
    private final j<PhotoPassURLProvider> urlProvider;

    private EZPrintsUrlApiClientImpl_Factory(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<f> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.oauthManagerProvider = jVar3;
    }

    public static EZPrintsUrlApiClientImpl_Factory create(j<y> jVar, j<PhotoPassURLProvider> jVar2, j<f> jVar3) {
        return new EZPrintsUrlApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static EZPrintsUrlApiClientImpl newInstance(y yVar, PhotoPassURLProvider photoPassURLProvider, f fVar) {
        return new EZPrintsUrlApiClientImpl(yVar, photoPassURLProvider, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlApiClientImpl m14get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassURLProvider) this.urlProvider.get(), (f) this.oauthManagerProvider.get());
    }
}
