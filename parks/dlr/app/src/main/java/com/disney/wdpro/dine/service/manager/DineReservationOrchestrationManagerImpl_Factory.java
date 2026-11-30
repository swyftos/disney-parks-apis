package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineReservationOrchestrationManagerImpl_Factory implements tk0.e<DineReservationOrchestrationManagerImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<DineItineraryCacheManager> dineItineraryCacheManagerProvider;
    private final tk0.j<ItineraryApiClient> itineraryApiClientProvider;
    private final tk0.j<x> timeProvider;

    private DineReservationOrchestrationManagerImpl_Factory(tk0.j<DineItineraryCacheManager> jVar, tk0.j<ItineraryApiClient> jVar2, tk0.j<DestinationCode> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<x> jVar5) {
        this.dineItineraryCacheManagerProvider = jVar;
        this.itineraryApiClientProvider = jVar2;
        this.destinationCodeProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static DineReservationOrchestrationManagerImpl_Factory create(tk0.j<DineItineraryCacheManager> jVar, tk0.j<ItineraryApiClient> jVar2, tk0.j<DestinationCode> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<x> jVar5) {
        return new DineReservationOrchestrationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DineReservationOrchestrationManagerImpl newInstance(DineItineraryCacheManager dineItineraryCacheManager, ItineraryApiClient itineraryApiClient, DestinationCode destinationCode, com.disney.wdpro.httpclient.authentication.f fVar, x xVar) {
        return new DineReservationOrchestrationManagerImpl(dineItineraryCacheManager, itineraryApiClient, destinationCode, fVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationOrchestrationManagerImpl m467get() {
        return newInstance((DineItineraryCacheManager) this.dineItineraryCacheManagerProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
