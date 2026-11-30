package com.disney.wdpro.ma.orion.domain.repositories.basket;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionBasketRepositoryImpl_Factory implements e<OrionBasketRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;

    private OrionBasketRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<o> jVar2) {
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionBasketRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<o> jVar2) {
        return new OrionBasketRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionBasketRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, o oVar) {
        return new OrionBasketRepositoryImpl(orionVASEaApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBasketRepositoryImpl m6get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
