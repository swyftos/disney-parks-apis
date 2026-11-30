package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtils;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmViewModel_Factory implements jm0.e<BookingConfirmViewModel> {
    private final jm0.j<AddOnSummaryResourceWrapper> addOnSummaryResourceWrapperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<BookingConfirmResourceWrapper> bookingConfirmResourceWrapperProvider;
    private final jm0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<ConfirmSessionProvider> confirmSessionProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final jm0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final jm0.j<DineBookingManager> dineBookingManagerProvider;
    private final jm0.j<DineConfiguration> dineConfigurationProvider;
    private final jm0.j<DineCrashHelper> dineCrashHelperProvider;
    private final jm0.j<DineReservationOrchestrationManager> dineReservationOrchestrationManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<DineItineraryCacheManager> itineraryCacheManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<BookingConfirmNavigator> navigatorProvider;
    private final jm0.j<PaymentDpayUtils> paymentDpayUtilsProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<ReservationDetailManager> reservationDetailManagerProvider;
    private final jm0.j<ConfirmResourceWrapper> resourceWrapperProvider;
    private final jm0.j<SpecialRequestStoreHelper> specialRequestStoreHelperProvider;
    private final jm0.j<x> timeProvider;

    private BookingConfirmViewModel_Factory(jm0.j<StickyEventBus> jVar, jm0.j<x> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<ConfirmResourceWrapper> jVar4, jm0.j<BookingConfirmResourceWrapper> jVar5, jm0.j<AddOnSummaryResourceWrapper> jVar6, jm0.j<DineDateTimeResourceWrapper> jVar7, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar8, jm0.j<DineBookingManager> jVar9, jm0.j<BookingConfirmNavigator> jVar10, jm0.j<SpecialRequestStoreHelper> jVar11, jm0.j<DineItineraryCacheManager> jVar12, jm0.j<DineAnalyticsHelper> jVar13, jm0.j<ConfirmSessionProvider> jVar14, jm0.j<com.disney.wdpro.commons.monitor.l> jVar15, jm0.j<RemoteConfiguration> jVar16, jm0.j<com.disney.wdpro.commons.utils.a> jVar17, jm0.j<DineCrashHelper> jVar18, jm0.j<DineReservationOrchestrationManager> jVar19, jm0.j<PaymentDpayUtils> jVar20, jm0.j<DineConfiguration> jVar21, jm0.j<AuthenticationManager> jVar22, jm0.j<BookingErrorMessageHandler> jVar23, jm0.j<ReservationDetailManager> jVar24, jm0.j<Context> jVar25) {
        this.busProvider = jVar;
        this.timeProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.resourceWrapperProvider = jVar4;
        this.bookingConfirmResourceWrapperProvider = jVar5;
        this.addOnSummaryResourceWrapperProvider = jVar6;
        this.dateTimeResourceWrapperProvider = jVar7;
        this.facetCategoryConfigProvider = jVar8;
        this.dineBookingManagerProvider = jVar9;
        this.navigatorProvider = jVar10;
        this.specialRequestStoreHelperProvider = jVar11;
        this.itineraryCacheManagerProvider = jVar12;
        this.dineAnalyticsHelperProvider = jVar13;
        this.confirmSessionProvider = jVar14;
        this.locationMonitorProvider = jVar15;
        this.remoteConfigurationProvider = jVar16;
        this.appVersionUtilsProvider = jVar17;
        this.dineCrashHelperProvider = jVar18;
        this.dineReservationOrchestrationManagerProvider = jVar19;
        this.paymentDpayUtilsProvider = jVar20;
        this.dineConfigurationProvider = jVar21;
        this.authenticationManagerProvider = jVar22;
        this.bookingErrorMessageHandlerProvider = jVar23;
        this.reservationDetailManagerProvider = jVar24;
        this.contextProvider = jVar25;
    }

    public static BookingConfirmViewModel_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<x> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<ConfirmResourceWrapper> jVar4, jm0.j<BookingConfirmResourceWrapper> jVar5, jm0.j<AddOnSummaryResourceWrapper> jVar6, jm0.j<DineDateTimeResourceWrapper> jVar7, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar8, jm0.j<DineBookingManager> jVar9, jm0.j<BookingConfirmNavigator> jVar10, jm0.j<SpecialRequestStoreHelper> jVar11, jm0.j<DineItineraryCacheManager> jVar12, jm0.j<DineAnalyticsHelper> jVar13, jm0.j<ConfirmSessionProvider> jVar14, jm0.j<com.disney.wdpro.commons.monitor.l> jVar15, jm0.j<RemoteConfiguration> jVar16, jm0.j<com.disney.wdpro.commons.utils.a> jVar17, jm0.j<DineCrashHelper> jVar18, jm0.j<DineReservationOrchestrationManager> jVar19, jm0.j<PaymentDpayUtils> jVar20, jm0.j<DineConfiguration> jVar21, jm0.j<AuthenticationManager> jVar22, jm0.j<BookingErrorMessageHandler> jVar23, jm0.j<ReservationDetailManager> jVar24, jm0.j<Context> jVar25) {
        return new BookingConfirmViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25);
    }

    public static BookingConfirmViewModel newInstance(StickyEventBus stickyEventBus, x xVar, ProfileManager profileManager, ConfirmResourceWrapper confirmResourceWrapper, BookingConfirmResourceWrapper bookingConfirmResourceWrapper, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, com.disney.wdpro.facilityui.manager.k kVar, DineBookingManager dineBookingManager, BookingConfirmNavigator bookingConfirmNavigator, SpecialRequestStoreHelper specialRequestStoreHelper, DineItineraryCacheManager dineItineraryCacheManager, DineAnalyticsHelper dineAnalyticsHelper, ConfirmSessionProvider confirmSessionProvider, com.disney.wdpro.commons.monitor.l lVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, DineCrashHelper dineCrashHelper, DineReservationOrchestrationManager dineReservationOrchestrationManager, PaymentDpayUtils paymentDpayUtils, DineConfiguration dineConfiguration, AuthenticationManager authenticationManager, BookingErrorMessageHandler bookingErrorMessageHandler, ReservationDetailManager reservationDetailManager, Context context) {
        return new BookingConfirmViewModel(stickyEventBus, xVar, profileManager, confirmResourceWrapper, bookingConfirmResourceWrapper, addOnSummaryResourceWrapper, dineDateTimeResourceWrapper, kVar, dineBookingManager, bookingConfirmNavigator, specialRequestStoreHelper, dineItineraryCacheManager, dineAnalyticsHelper, confirmSessionProvider, lVar, remoteConfiguration, aVar, dineCrashHelper, dineReservationOrchestrationManager, paymentDpayUtils, dineConfiguration, authenticationManager, bookingErrorMessageHandler, reservationDetailManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmViewModel m185get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (x) this.timeProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ConfirmResourceWrapper) this.resourceWrapperProvider.get(), (BookingConfirmResourceWrapper) this.bookingConfirmResourceWrapperProvider.get(), (AddOnSummaryResourceWrapper) this.addOnSummaryResourceWrapperProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (BookingConfirmNavigator) this.navigatorProvider.get(), (SpecialRequestStoreHelper) this.specialRequestStoreHelperProvider.get(), (DineItineraryCacheManager) this.itineraryCacheManagerProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (DineReservationOrchestrationManager) this.dineReservationOrchestrationManagerProvider.get(), (PaymentDpayUtils) this.paymentDpayUtilsProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (ReservationDetailManager) this.reservationDetailManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
