package com.disney.wdpro.ma.detail.domain.repositories.cancel;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class CancelEntitlementsRepositoryImpl_Factory implements e<CancelEntitlementsRepositoryImpl> {
    private final j<MADetailVASApiClient> apiClientProvider;
    private final j<f> authManagerProvider;

    private CancelEntitlementsRepositoryImpl_Factory(j<MADetailVASApiClient> jVar, j<f> jVar2) {
        this.apiClientProvider = jVar;
        this.authManagerProvider = jVar2;
    }

    public static CancelEntitlementsRepositoryImpl_Factory create(j<MADetailVASApiClient> jVar, j<f> jVar2) {
        return new CancelEntitlementsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static CancelEntitlementsRepositoryImpl newInstance(MADetailVASApiClient mADetailVASApiClient, f fVar) {
        return new CancelEntitlementsRepositoryImpl(mADetailVASApiClient, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelEntitlementsRepositoryImpl m13get() {
        return newInstance((MADetailVASApiClient) this.apiClientProvider.get(), (f) this.authManagerProvider.get());
    }
}
