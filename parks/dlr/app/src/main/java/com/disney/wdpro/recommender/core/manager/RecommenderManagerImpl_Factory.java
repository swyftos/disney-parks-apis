package com.disney.wdpro.recommender.core.manager;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderManagerImpl_Factory implements e<RecommenderManagerImpl> {
    private final j<RecommenderServiceApi> apiProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<RecommenderGenieVASServiceApi> genieVASApiProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;

    private RecommenderManagerImpl_Factory(j<RecommenderServiceApi> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<ItineraryCacheApiClient> jVar3, j<DestinationCode> jVar4) {
        this.apiProvider = jVar;
        this.genieVASApiProvider = jVar2;
        this.itineraryCacheApiClientProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static RecommenderManagerImpl_Factory create(j<RecommenderServiceApi> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<ItineraryCacheApiClient> jVar3, j<DestinationCode> jVar4) {
        return new RecommenderManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderManagerImpl newInstance(RecommenderServiceApi recommenderServiceApi, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, ItineraryCacheApiClient itineraryCacheApiClient, DestinationCode destinationCode) {
        return new RecommenderManagerImpl(recommenderServiceApi, recommenderGenieVASServiceApi, itineraryCacheApiClient, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderManagerImpl m138get() {
        return newInstance((RecommenderServiceApi) this.apiProvider.get(), (RecommenderGenieVASServiceApi) this.genieVASApiProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
