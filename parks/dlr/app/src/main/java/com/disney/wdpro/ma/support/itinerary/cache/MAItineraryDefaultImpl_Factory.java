package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MAItineraryDefaultImpl_Factory implements e<MAItineraryDefaultImpl> {
    private final j<o> crashHelperProvider;
    private final j<MAEntitlementGuestDetailsProvider> entitlementGuestDetailsProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<x> timeProvider;

    private MAItineraryDefaultImpl_Factory(j<ItineraryCacheApiClient> jVar, j<n> jVar2, j<o> jVar3, j<x> jVar4, j<MAEntitlementGuestDetailsProvider> jVar5) {
        this.itineraryCacheApiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.timeProvider = jVar4;
        this.entitlementGuestDetailsProvider = jVar5;
    }

    public static MAItineraryDefaultImpl_Factory create(j<ItineraryCacheApiClient> jVar, j<n> jVar2, j<o> jVar3, j<x> jVar4, j<MAEntitlementGuestDetailsProvider> jVar5) {
        return new MAItineraryDefaultImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MAItineraryDefaultImpl newInstance(ItineraryCacheApiClient itineraryCacheApiClient, n nVar, o oVar, x xVar, MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider) {
        return new MAItineraryDefaultImpl(itineraryCacheApiClient, nVar, oVar, xVar, mAEntitlementGuestDetailsProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAItineraryDefaultImpl m13get() {
        return newInstance((ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get(), (x) this.timeProvider.get(), (MAEntitlementGuestDetailsProvider) this.entitlementGuestDetailsProvider.get());
    }
}
