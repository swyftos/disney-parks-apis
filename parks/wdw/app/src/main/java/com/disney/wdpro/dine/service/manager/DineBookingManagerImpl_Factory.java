package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import oo.a0;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingManagerImpl_Factory implements jm0.e<DineBookingManagerImpl> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<oo.e> closedRestaurantsRepositoryProvider;
    private final jm0.j<FacilityFacetHelper> dineFacilityFacetHelperProvider;
    private final jm0.j<DineSearchCalendarManager> dineResortReservationManagerProvider;
    private final jm0.j<DestinationCode> mDestinationCodeProvider;
    private final jm0.j<DiningApiClient> mDiningApiClientProvider;
    private final jm0.j<oo.m> mFacilityRepositoryProvider;
    private final jm0.j<ItineraryApiClient> mItineraryApiClientProvider;
    private final jm0.j<a0> mMealPeriodRepositoryProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> syncFacilityManagerProvider;
    private final jm0.j<x> timeProvider;

    private DineBookingManagerImpl_Factory(jm0.j<oo.m> jVar, jm0.j<ItineraryApiClient> jVar2, jm0.j<DineSearchCalendarManager> jVar3, jm0.j<DiningApiClient> jVar4, jm0.j<DestinationCode> jVar5, jm0.j<x> jVar6, jm0.j<a0> jVar7, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar8, jm0.j<oo.e> jVar9, jm0.j<FacilityFacetHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<ProfileManager> jVar13, jm0.j<AuthenticationManager> jVar14) {
        this.mFacilityRepositoryProvider = jVar;
        this.mItineraryApiClientProvider = jVar2;
        this.dineResortReservationManagerProvider = jVar3;
        this.mDiningApiClientProvider = jVar4;
        this.mDestinationCodeProvider = jVar5;
        this.timeProvider = jVar6;
        this.mMealPeriodRepositoryProvider = jVar7;
        this.syncFacilityManagerProvider = jVar8;
        this.closedRestaurantsRepositoryProvider = jVar9;
        this.dineFacilityFacetHelperProvider = jVar10;
        this.remoteConfigurationProvider = jVar11;
        this.appVersionUtilsProvider = jVar12;
        this.profileManagerProvider = jVar13;
        this.authenticationManagerProvider = jVar14;
    }

    public static DineBookingManagerImpl_Factory create(jm0.j<oo.m> jVar, jm0.j<ItineraryApiClient> jVar2, jm0.j<DineSearchCalendarManager> jVar3, jm0.j<DiningApiClient> jVar4, jm0.j<DestinationCode> jVar5, jm0.j<x> jVar6, jm0.j<a0> jVar7, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar8, jm0.j<oo.e> jVar9, jm0.j<FacilityFacetHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<ProfileManager> jVar13, jm0.j<AuthenticationManager> jVar14) {
        return new DineBookingManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static DineBookingManagerImpl newInstance(oo.m mVar, ItineraryApiClient itineraryApiClient, DineSearchCalendarManager dineSearchCalendarManager, DiningApiClient diningApiClient, DestinationCode destinationCode, x xVar, a0 a0Var, com.disney.wdpro.facilityui.manager.p pVar, oo.e eVar, FacilityFacetHelper facilityFacetHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ProfileManager profileManager, AuthenticationManager authenticationManager) {
        return new DineBookingManagerImpl(mVar, itineraryApiClient, dineSearchCalendarManager, diningApiClient, destinationCode, xVar, a0Var, pVar, eVar, facilityFacetHelper, remoteConfiguration, aVar, profileManager, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineBookingManagerImpl m545get() {
        return newInstance((oo.m) this.mFacilityRepositoryProvider.get(), (ItineraryApiClient) this.mItineraryApiClientProvider.get(), (DineSearchCalendarManager) this.dineResortReservationManagerProvider.get(), (DiningApiClient) this.mDiningApiClientProvider.get(), (DestinationCode) this.mDestinationCodeProvider.get(), (x) this.timeProvider.get(), (a0) this.mMealPeriodRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.syncFacilityManagerProvider.get(), (oo.e) this.closedRestaurantsRepositoryProvider.get(), (FacilityFacetHelper) this.dineFacilityFacetHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
