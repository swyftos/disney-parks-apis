package com.disney.wdpro.dinecheckin.precheckin.interactor;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineReservationDataProviderImpl_Factory implements jm0.e<DineReservationDataProviderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<p> facilityUIManagerProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<LoadItineraryItemsInteractor> loadItineraryItemsInteractorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private DineReservationDataProviderImpl_Factory(j<p> jVar, j<ProfileManager> jVar2, j<AuthenticationManager> jVar3, j<DestinationCode> jVar4, j<ItineraryApiClient> jVar5, j<x> jVar6, j<LoadItineraryItemsInteractor> jVar7) {
        this.facilityUIManagerProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.destinationCodeProvider = jVar4;
        this.itineraryApiClientProvider = jVar5;
        this.timeProvider = jVar6;
        this.loadItineraryItemsInteractorProvider = jVar7;
    }

    public static DineReservationDataProviderImpl_Factory create(j<p> jVar, j<ProfileManager> jVar2, j<AuthenticationManager> jVar3, j<DestinationCode> jVar4, j<ItineraryApiClient> jVar5, j<x> jVar6, j<LoadItineraryItemsInteractor> jVar7) {
        return new DineReservationDataProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DineReservationDataProviderImpl newInstance(p pVar, ProfileManager profileManager, AuthenticationManager authenticationManager, DestinationCode destinationCode, ItineraryApiClient itineraryApiClient, x xVar, LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        return new DineReservationDataProviderImpl(pVar, profileManager, authenticationManager, destinationCode, itineraryApiClient, xVar, loadItineraryItemsInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationDataProviderImpl m157get() {
        return newInstance((p) this.facilityUIManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (x) this.timeProvider.get(), (LoadItineraryItemsInteractor) this.loadItineraryItemsInteractorProvider.get());
    }
}
