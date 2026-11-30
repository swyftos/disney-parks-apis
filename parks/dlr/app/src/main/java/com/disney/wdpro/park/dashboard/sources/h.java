package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h implements tk0.e<g> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;

    private h(tk0.j<ItineraryCacheApiClient> jVar, tk0.j<com.disney.wdpro.park.analytics.f> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<MyPlansDashboardRepository> jVar4) {
        this.itineraryCacheApiClientProvider = jVar;
        this.analyticsUtilProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.myPlansDashboardRepositoryProvider = jVar4;
    }

    public static h a(tk0.j<ItineraryCacheApiClient> jVar, tk0.j<com.disney.wdpro.park.analytics.f> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<MyPlansDashboardRepository> jVar4) {
        return new h(jVar, jVar2, jVar3, jVar4);
    }

    public static g c(ItineraryCacheApiClient itineraryCacheApiClient, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.commons.utils.a aVar, MyPlansDashboardRepository myPlansDashboardRepository) {
        return new g(itineraryCacheApiClient, fVar, aVar, myPlansDashboardRepository);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get());
    }
}
