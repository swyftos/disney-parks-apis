package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MARedemptionRepositoryImpl_Factory implements e<MARedemptionRepositoryImpl> {
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<MAItineraryRedemptionMapper> redemptionMapperProvider;

    private MARedemptionRepositoryImpl_Factory(j<ItineraryCacheApiClient> jVar, j<MAItineraryRedemptionMapper> jVar2, j<n> jVar3) {
        this.itineraryCacheApiClientProvider = jVar;
        this.redemptionMapperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static MARedemptionRepositoryImpl_Factory create(j<ItineraryCacheApiClient> jVar, j<MAItineraryRedemptionMapper> jVar2, j<n> jVar3) {
        return new MARedemptionRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MARedemptionRepositoryImpl newInstance(ItineraryCacheApiClient itineraryCacheApiClient, MAItineraryRedemptionMapper mAItineraryRedemptionMapper, n nVar) {
        return new MARedemptionRepositoryImpl(itineraryCacheApiClient, mAItineraryRedemptionMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedemptionRepositoryImpl m28get() {
        return newInstance((ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (MAItineraryRedemptionMapper) this.redemptionMapperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
