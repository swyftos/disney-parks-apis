package com.disney.wdpro.dine.mvvm.reservation.detail;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailViewModel_Factory implements tk0.e<ReservationDetailViewModel> {
    private final tk0.j<AddOnSummaryResourceWrapper> addOnSummaryResourceWrapperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<AvatarUtil> avatarUtilProvider;
    private final tk0.j<CBCommerceDineDetailManager> cbCommerceDineDetailManagerProvider;
    private final tk0.j<DineCheckInConfiguration> checkInConfigurationProvider;
    private final tk0.j<ConfirmResourceWrapper> confirmResourceWrapperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<DineConfiguration> dineConfigurationProvider;
    private final tk0.j<DineCrashHelper> dineCrashHelperProvider;
    private final tk0.j<DineItineraryCacheManager> dineItineraryCacheManagerProvider;
    private final tk0.j<DineReservationCheckInInteractor> dineReservationCheckInInteractorProvider;
    private final tk0.j<DineReservationOrchestrationManager> dineReservationOrchestrationManagerProvider;
    private final tk0.j<StickyEventBus> eventBusProvider;
    private final tk0.j<FacilityFacetHelper> facilityFacetHelperProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<l> locationMonitorProvider;
    private final tk0.j<ReservationDetailActivityNavigator> navigatorProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<ReservationDetailManager> reservationDetailManagerProvider;
    private final tk0.j<ReservationDetailResourceWrapper> reservationDetailResourceWrapperProvider;
    private final tk0.j<SpecialRequestResourceWrapper> specialRequestResourceWrapperProvider;
    private final tk0.j<n> syncFacilityManagerProvider;
    private final tk0.j<x> timeProvider;

    private ReservationDetailViewModel_Factory(tk0.j<x> jVar, tk0.j<ReservationDetailActivityNavigator> jVar2, tk0.j<ReservationDetailManager> jVar3, tk0.j<ReservationDetailResourceWrapper> jVar4, tk0.j<AddOnSummaryResourceWrapper> jVar5, tk0.j<DineDateTimeResourceWrapper> jVar6, tk0.j<ConfirmResourceWrapper> jVar7, tk0.j<SpecialRequestResourceWrapper> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.utils.a> jVar10, tk0.j<DineConfiguration> jVar11, tk0.j<DineCheckInConfiguration> jVar12, tk0.j<FacilityFacetHelper> jVar13, tk0.j<DineAnalyticsHelper> jVar14, tk0.j<DineItineraryCacheManager> jVar15, tk0.j<ItineraryCacheApiClient> jVar16, tk0.j<AvatarUtil> jVar17, tk0.j<DineCrashHelper> jVar18, tk0.j<DineReservationOrchestrationManager> jVar19, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar20, tk0.j<l> jVar21, tk0.j<DineReservationCheckInInteractor> jVar22, tk0.j<n> jVar23, tk0.j<StickyEventBus> jVar24, tk0.j<ProfileManager> jVar25, tk0.j<Context> jVar26, tk0.j<CBCommerceDineDetailManager> jVar27) {
        this.timeProvider = jVar;
        this.navigatorProvider = jVar2;
        this.reservationDetailManagerProvider = jVar3;
        this.reservationDetailResourceWrapperProvider = jVar4;
        this.addOnSummaryResourceWrapperProvider = jVar5;
        this.dateTimeResourceWrapperProvider = jVar6;
        this.confirmResourceWrapperProvider = jVar7;
        this.specialRequestResourceWrapperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.dineConfigurationProvider = jVar11;
        this.checkInConfigurationProvider = jVar12;
        this.facilityFacetHelperProvider = jVar13;
        this.dineAnalyticsHelperProvider = jVar14;
        this.dineItineraryCacheManagerProvider = jVar15;
        this.itineraryCacheApiClientProvider = jVar16;
        this.avatarUtilProvider = jVar17;
        this.dineCrashHelperProvider = jVar18;
        this.dineReservationOrchestrationManagerProvider = jVar19;
        this.authenticationManagerProvider = jVar20;
        this.locationMonitorProvider = jVar21;
        this.dineReservationCheckInInteractorProvider = jVar22;
        this.syncFacilityManagerProvider = jVar23;
        this.eventBusProvider = jVar24;
        this.profileManagerProvider = jVar25;
        this.contextProvider = jVar26;
        this.cbCommerceDineDetailManagerProvider = jVar27;
    }

    public static ReservationDetailViewModel_Factory create(tk0.j<x> jVar, tk0.j<ReservationDetailActivityNavigator> jVar2, tk0.j<ReservationDetailManager> jVar3, tk0.j<ReservationDetailResourceWrapper> jVar4, tk0.j<AddOnSummaryResourceWrapper> jVar5, tk0.j<DineDateTimeResourceWrapper> jVar6, tk0.j<ConfirmResourceWrapper> jVar7, tk0.j<SpecialRequestResourceWrapper> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.utils.a> jVar10, tk0.j<DineConfiguration> jVar11, tk0.j<DineCheckInConfiguration> jVar12, tk0.j<FacilityFacetHelper> jVar13, tk0.j<DineAnalyticsHelper> jVar14, tk0.j<DineItineraryCacheManager> jVar15, tk0.j<ItineraryCacheApiClient> jVar16, tk0.j<AvatarUtil> jVar17, tk0.j<DineCrashHelper> jVar18, tk0.j<DineReservationOrchestrationManager> jVar19, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar20, tk0.j<l> jVar21, tk0.j<DineReservationCheckInInteractor> jVar22, tk0.j<n> jVar23, tk0.j<StickyEventBus> jVar24, tk0.j<ProfileManager> jVar25, tk0.j<Context> jVar26, tk0.j<CBCommerceDineDetailManager> jVar27) {
        return new ReservationDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27);
    }

    public static ReservationDetailViewModel newInstance(x xVar, ReservationDetailActivityNavigator reservationDetailActivityNavigator, ReservationDetailManager reservationDetailManager, ReservationDetailResourceWrapper reservationDetailResourceWrapper, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, ConfirmResourceWrapper confirmResourceWrapper, SpecialRequestResourceWrapper specialRequestResourceWrapper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, DineConfiguration dineConfiguration, DineCheckInConfiguration dineCheckInConfiguration, FacilityFacetHelper facilityFacetHelper, DineAnalyticsHelper dineAnalyticsHelper, DineItineraryCacheManager dineItineraryCacheManager, ItineraryCacheApiClient itineraryCacheApiClient, AvatarUtil avatarUtil, DineCrashHelper dineCrashHelper, DineReservationOrchestrationManager dineReservationOrchestrationManager, com.disney.wdpro.httpclient.authentication.f fVar, l lVar, DineReservationCheckInInteractor dineReservationCheckInInteractor, n nVar, StickyEventBus stickyEventBus, ProfileManager profileManager, Context context, CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        return new ReservationDetailViewModel(xVar, reservationDetailActivityNavigator, reservationDetailManager, reservationDetailResourceWrapper, addOnSummaryResourceWrapper, dineDateTimeResourceWrapper, confirmResourceWrapper, specialRequestResourceWrapper, remoteConfiguration, aVar, dineConfiguration, dineCheckInConfiguration, facilityFacetHelper, dineAnalyticsHelper, dineItineraryCacheManager, itineraryCacheApiClient, avatarUtil, dineCrashHelper, dineReservationOrchestrationManager, fVar, lVar, dineReservationCheckInInteractor, nVar, stickyEventBus, profileManager, context, cBCommerceDineDetailManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailViewModel m375get() {
        return newInstance((x) this.timeProvider.get(), (ReservationDetailActivityNavigator) this.navigatorProvider.get(), (ReservationDetailManager) this.reservationDetailManagerProvider.get(), (ReservationDetailResourceWrapper) this.reservationDetailResourceWrapperProvider.get(), (AddOnSummaryResourceWrapper) this.addOnSummaryResourceWrapperProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (ConfirmResourceWrapper) this.confirmResourceWrapperProvider.get(), (SpecialRequestResourceWrapper) this.specialRequestResourceWrapperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (DineCheckInConfiguration) this.checkInConfigurationProvider.get(), (FacilityFacetHelper) this.facilityFacetHelperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (DineItineraryCacheManager) this.dineItineraryCacheManagerProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (AvatarUtil) this.avatarUtilProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (DineReservationOrchestrationManager) this.dineReservationOrchestrationManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (l) this.locationMonitorProvider.get(), (DineReservationCheckInInteractor) this.dineReservationCheckInInteractorProvider.get(), (n) this.syncFacilityManagerProvider.get(), (StickyEventBus) this.eventBusProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (Context) this.contextProvider.get(), (CBCommerceDineDetailManager) this.cbCommerceDineDetailManagerProvider.get());
    }
}
