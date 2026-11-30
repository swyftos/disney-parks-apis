package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOfferRepositoryImpl_Factory implements e<OrionOfferRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<OrionBasketMapper> basketMapperProvider;
    private final j<OrionOfferMapper> offerMapperProvider;

    private OrionOfferRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<OrionOfferMapper> jVar2, j<OrionBasketMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.offerMapperProvider = jVar2;
        this.basketMapperProvider = jVar3;
    }

    public static OrionOfferRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<OrionOfferMapper> jVar2, j<OrionBasketMapper> jVar3) {
        return new OrionOfferRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionOfferRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, OrionOfferMapper orionOfferMapper, OrionBasketMapper orionBasketMapper) {
        return new OrionOfferRepositoryImpl(orionVASEaApiClient, orionOfferMapper, orionBasketMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOfferRepositoryImpl m63get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (OrionOfferMapper) this.offerMapperProvider.get(), (OrionBasketMapper) this.basketMapperProvider.get());
    }
}
