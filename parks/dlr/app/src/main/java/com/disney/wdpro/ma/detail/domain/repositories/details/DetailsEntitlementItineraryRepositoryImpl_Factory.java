package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.itinerary.LineEntitlementToEntitlementDetailsMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class DetailsEntitlementItineraryRepositoryImpl_Factory implements e<DetailsEntitlementItineraryRepositoryImpl> {
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<LineEntitlementToEntitlementDetailsMapper> responseMapperProvider;

    private DetailsEntitlementItineraryRepositoryImpl_Factory(j<ItineraryCacheApiClient> jVar, j<LineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3) {
        this.itineraryCacheApiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static DetailsEntitlementItineraryRepositoryImpl_Factory create(j<ItineraryCacheApiClient> jVar, j<LineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3) {
        return new DetailsEntitlementItineraryRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DetailsEntitlementItineraryRepositoryImpl newInstance(ItineraryCacheApiClient itineraryCacheApiClient, LineEntitlementToEntitlementDetailsMapper lineEntitlementToEntitlementDetailsMapper, n nVar) {
        return new DetailsEntitlementItineraryRepositoryImpl(itineraryCacheApiClient, lineEntitlementToEntitlementDetailsMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementItineraryRepositoryImpl m17get() {
        return newInstance((ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (LineEntitlementToEntitlementDetailsMapper) this.responseMapperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
