package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;

/* JADX INFO: loaded from: classes33.dex */
public final class DineReservationOrchestrationManagerImpl_Factory implements jm0.e<DineReservationOrchestrationManagerImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<DineItineraryCacheManager> dineItineraryCacheManagerProvider;
    private final jm0.j<ItineraryApiClient> itineraryApiClientProvider;
    private final jm0.j<x> timeProvider;

    private DineReservationOrchestrationManagerImpl_Factory(jm0.j<DineItineraryCacheManager> jVar, jm0.j<ItineraryApiClient> jVar2, jm0.j<DestinationCode> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<x> jVar5) {
        this.dineItineraryCacheManagerProvider = jVar;
        this.itineraryApiClientProvider = jVar2;
        this.destinationCodeProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static DineReservationOrchestrationManagerImpl_Factory create(jm0.j<DineItineraryCacheManager> jVar, jm0.j<ItineraryApiClient> jVar2, jm0.j<DestinationCode> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<x> jVar5) {
        return new DineReservationOrchestrationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DineReservationOrchestrationManagerImpl newInstance(DineItineraryCacheManager dineItineraryCacheManager, ItineraryApiClient itineraryApiClient, DestinationCode destinationCode, AuthenticationManager authenticationManager, x xVar) {
        return new DineReservationOrchestrationManagerImpl(dineItineraryCacheManager, itineraryApiClient, destinationCode, authenticationManager, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationOrchestrationManagerImpl m547get() {
        return newInstance((DineItineraryCacheManager) this.dineItineraryCacheManagerProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
