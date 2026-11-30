package com.disney.wdpro.ma.orion.domain.repositories.plans;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPlanRepositoryImpl_Factory implements e<OrionPlanRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;

    private OrionPlanRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar) {
        this.apiClientProvider = jVar;
    }

    public static OrionPlanRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar) {
        return new OrionPlanRepositoryImpl_Factory(jVar);
    }

    public static OrionPlanRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient) {
        return new OrionPlanRepositoryImpl(orionVASEaApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPlanRepositoryImpl m89get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get());
    }
}
