package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDineReservationDataProviderFactory implements tk0.e<DineReservationDataProvider> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<n> facilityUIManagerProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<LoadItineraryItemsInteractor> loadItineraryItemsInteractorProvider;
    private final DineCheckInModule module;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private DineCheckInModule_ProvideDineReservationDataProviderFactory(DineCheckInModule dineCheckInModule, j<n> jVar, j<ProfileManager> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<DestinationCode> jVar4, j<ItineraryApiClient> jVar5, j<x> jVar6, j<LoadItineraryItemsInteractor> jVar7) {
        this.module = dineCheckInModule;
        this.facilityUIManagerProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.destinationCodeProvider = jVar4;
        this.itineraryApiClientProvider = jVar5;
        this.timeProvider = jVar6;
        this.loadItineraryItemsInteractorProvider = jVar7;
    }

    public static DineCheckInModule_ProvideDineReservationDataProviderFactory create(DineCheckInModule dineCheckInModule, j<n> jVar, j<ProfileManager> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<DestinationCode> jVar4, j<ItineraryApiClient> jVar5, j<x> jVar6, j<LoadItineraryItemsInteractor> jVar7) {
        return new DineCheckInModule_ProvideDineReservationDataProviderFactory(dineCheckInModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DineReservationDataProvider provideDineReservationDataProvider(DineCheckInModule dineCheckInModule, n nVar, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, DestinationCode destinationCode, ItineraryApiClient itineraryApiClient, x xVar, LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        return (DineReservationDataProvider) i.e(dineCheckInModule.provideDineReservationDataProvider(nVar, profileManager, fVar, destinationCode, itineraryApiClient, xVar, loadItineraryItemsInteractor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationDataProvider m106get() {
        return provideDineReservationDataProvider(this.module, (n) this.facilityUIManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (x) this.timeProvider.get(), (LoadItineraryItemsInteractor) this.loadItineraryItemsInteractorProvider.get());
    }
}
