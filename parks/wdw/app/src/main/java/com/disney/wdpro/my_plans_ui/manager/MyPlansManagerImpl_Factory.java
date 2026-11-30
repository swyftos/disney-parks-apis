package com.disney.wdpro.my_plans_ui.manager;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansManagerImpl_Factory implements e<MyPlansManagerImpl> {
    private final j<ItineraryCacheApiClient> cacheApiClientProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;

    private MyPlansManagerImpl_Factory(j<ItineraryApiClient> jVar, j<MyPlansConfiguration> jVar2, j<ItineraryCacheApiClient> jVar3) {
        this.itineraryApiClientProvider = jVar;
        this.myPlansConfigurationProvider = jVar2;
        this.cacheApiClientProvider = jVar3;
    }

    public static MyPlansManagerImpl_Factory create(j<ItineraryApiClient> jVar, j<MyPlansConfiguration> jVar2, j<ItineraryCacheApiClient> jVar3) {
        return new MyPlansManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MyPlansManagerImpl newInstance(ItineraryApiClient itineraryApiClient, a<MyPlansConfiguration> aVar, ItineraryCacheApiClient itineraryCacheApiClient) {
        return new MyPlansManagerImpl(itineraryApiClient, aVar, itineraryCacheApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansManagerImpl m266get() {
        return newInstance((ItineraryApiClient) this.itineraryApiClientProvider.get(), d.c(this.myPlansConfigurationProvider), (ItineraryCacheApiClient) this.cacheApiClientProvider.get());
    }
}
