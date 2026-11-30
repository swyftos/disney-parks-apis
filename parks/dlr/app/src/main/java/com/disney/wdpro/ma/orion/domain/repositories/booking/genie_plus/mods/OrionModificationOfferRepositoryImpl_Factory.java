package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionModificationOfferRepositoryImpl_Factory implements e<OrionModificationOfferRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionFlexModsOfferMapper> offerMapperProvider;

    private OrionModificationOfferRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<OrionFlexModsOfferMapper> jVar2, j<o> jVar3) {
        this.apiClientProvider = jVar;
        this.offerMapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionModificationOfferRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<OrionFlexModsOfferMapper> jVar2, j<o> jVar3) {
        return new OrionModificationOfferRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionModificationOfferRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, OrionFlexModsOfferMapper orionFlexModsOfferMapper, o oVar) {
        return new OrionModificationOfferRepositoryImpl(orionVASEaApiClient, orionFlexModsOfferMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionModificationOfferRepositoryImpl m12get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (OrionFlexModsOfferMapper) this.offerMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
