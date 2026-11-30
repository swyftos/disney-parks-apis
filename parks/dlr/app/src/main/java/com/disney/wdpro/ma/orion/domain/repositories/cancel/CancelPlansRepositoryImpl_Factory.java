package com.disney.wdpro.ma.orion.domain.repositories.cancel;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class CancelPlansRepositoryImpl_Factory implements e<CancelPlansRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;

    private CancelPlansRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar) {
        this.apiClientProvider = jVar;
    }

    public static CancelPlansRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar) {
        return new CancelPlansRepositoryImpl_Factory(jVar);
    }

    public static CancelPlansRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient) {
        return new CancelPlansRepositoryImpl(orionVASEaApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelPlansRepositoryImpl m16get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get());
    }
}
