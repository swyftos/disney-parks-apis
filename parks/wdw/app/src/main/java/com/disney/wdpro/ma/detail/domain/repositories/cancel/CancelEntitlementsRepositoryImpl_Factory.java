package com.disney.wdpro.ma.detail.domain.repositories.cancel;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class CancelEntitlementsRepositoryImpl_Factory implements e<CancelEntitlementsRepositoryImpl> {
    private final j<MADetailVASApiClient> apiClientProvider;
    private final j<AuthenticationManager> authManagerProvider;

    private CancelEntitlementsRepositoryImpl_Factory(j<MADetailVASApiClient> jVar, j<AuthenticationManager> jVar2) {
        this.apiClientProvider = jVar;
        this.authManagerProvider = jVar2;
    }

    public static CancelEntitlementsRepositoryImpl_Factory create(j<MADetailVASApiClient> jVar, j<AuthenticationManager> jVar2) {
        return new CancelEntitlementsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static CancelEntitlementsRepositoryImpl newInstance(MADetailVASApiClient mADetailVASApiClient, AuthenticationManager authenticationManager) {
        return new CancelEntitlementsRepositoryImpl(mADetailVASApiClient, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelEntitlementsRepositoryImpl m13get() {
        return newInstance((MADetailVASApiClient) this.apiClientProvider.get(), (AuthenticationManager) this.authManagerProvider.get());
    }
}
