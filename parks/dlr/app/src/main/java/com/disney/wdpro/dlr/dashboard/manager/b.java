package com.disney.wdpro.dlr.dashboard.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.park.dashboard.sources.q0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements e<a> {
    private final j<o> crashHelperProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<x> timeProvider;
    private final j<q0> translateUIItineraryToNextPlanProvider;

    private b(j<x> jVar, j<ItineraryCacheApiClient> jVar2, j<o> jVar3, j<q0> jVar4) {
        this.timeProvider = jVar;
        this.itineraryCacheApiClientProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.translateUIItineraryToNextPlanProvider = jVar4;
    }

    public static b a(j<x> jVar, j<ItineraryCacheApiClient> jVar2, j<o> jVar3, j<q0> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(x xVar, ItineraryCacheApiClient itineraryCacheApiClient, o oVar, q0 q0Var) {
        return new a(xVar, itineraryCacheApiClient, oVar, q0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((x) this.timeProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (o) this.crashHelperProvider.get(), (q0) this.translateUIItineraryToNextPlanProvider.get());
    }
}
