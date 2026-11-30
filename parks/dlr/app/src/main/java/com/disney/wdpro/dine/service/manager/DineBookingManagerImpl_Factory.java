package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingManagerImpl_Factory implements tk0.e<DineBookingManagerImpl> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<yn.d> closedRestaurantsRepositoryProvider;
    private final tk0.j<FacilityFacetHelper> dineFacilityFacetHelperProvider;
    private final tk0.j<DineSearchCalendarManager> dineResortReservationManagerProvider;
    private final tk0.j<DestinationCode> mDestinationCodeProvider;
    private final tk0.j<DiningApiClient> mDiningApiClientProvider;
    private final tk0.j<yn.l> mFacilityRepositoryProvider;
    private final tk0.j<ItineraryApiClient> mItineraryApiClientProvider;
    private final tk0.j<z> mMealPeriodRepositoryProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;
    private final tk0.j<x> timeProvider;

    private DineBookingManagerImpl_Factory(tk0.j<yn.l> jVar, tk0.j<ItineraryApiClient> jVar2, tk0.j<DineSearchCalendarManager> jVar3, tk0.j<DiningApiClient> jVar4, tk0.j<DestinationCode> jVar5, tk0.j<x> jVar6, tk0.j<z> jVar7, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar8, tk0.j<yn.d> jVar9, tk0.j<FacilityFacetHelper> jVar10, tk0.j<RemoteConfiguration> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12, tk0.j<ProfileManager> jVar13, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar14) {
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

    public static DineBookingManagerImpl_Factory create(tk0.j<yn.l> jVar, tk0.j<ItineraryApiClient> jVar2, tk0.j<DineSearchCalendarManager> jVar3, tk0.j<DiningApiClient> jVar4, tk0.j<DestinationCode> jVar5, tk0.j<x> jVar6, tk0.j<z> jVar7, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar8, tk0.j<yn.d> jVar9, tk0.j<FacilityFacetHelper> jVar10, tk0.j<RemoteConfiguration> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12, tk0.j<ProfileManager> jVar13, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar14) {
        return new DineBookingManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static DineBookingManagerImpl newInstance(yn.l lVar, ItineraryApiClient itineraryApiClient, DineSearchCalendarManager dineSearchCalendarManager, DiningApiClient diningApiClient, DestinationCode destinationCode, x xVar, z zVar, com.disney.wdpro.facilityui.manager.n nVar, yn.d dVar, FacilityFacetHelper facilityFacetHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new DineBookingManagerImpl(lVar, itineraryApiClient, dineSearchCalendarManager, diningApiClient, destinationCode, xVar, zVar, nVar, dVar, facilityFacetHelper, remoteConfiguration, aVar, profileManager, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineBookingManagerImpl m465get() {
        return newInstance((yn.l) this.mFacilityRepositoryProvider.get(), (ItineraryApiClient) this.mItineraryApiClientProvider.get(), (DineSearchCalendarManager) this.dineResortReservationManagerProvider.get(), (DiningApiClient) this.mDiningApiClientProvider.get(), (DestinationCode) this.mDestinationCodeProvider.get(), (x) this.timeProvider.get(), (z) this.mMealPeriodRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (yn.d) this.closedRestaurantsRepositoryProvider.get(), (FacilityFacetHelper) this.dineFacilityFacetHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
