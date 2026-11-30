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
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmViewModel_Factory implements tk0.e<BookingConfirmViewModel> {
    private final tk0.j<AddOnSummaryResourceWrapper> addOnSummaryResourceWrapperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<BookingConfirmResourceWrapper> bookingConfirmResourceWrapperProvider;
    private final tk0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<ConfirmSessionProvider> confirmSessionProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<DineBookingManager> dineBookingManagerProvider;
    private final tk0.j<DineConfiguration> dineConfigurationProvider;
    private final tk0.j<DineCrashHelper> dineCrashHelperProvider;
    private final tk0.j<DineReservationOrchestrationManager> dineReservationOrchestrationManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<DineItineraryCacheManager> itineraryCacheManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<BookingConfirmNavigator> navigatorProvider;
    private final tk0.j<PaymentDpayUtils> paymentDpayUtilsProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<ReservationDetailManager> reservationDetailManagerProvider;
    private final tk0.j<ConfirmResourceWrapper> resourceWrapperProvider;
    private final tk0.j<SpecialRequestStoreHelper> specialRequestStoreHelperProvider;
    private final tk0.j<x> timeProvider;

    private BookingConfirmViewModel_Factory(tk0.j<StickyEventBus> jVar, tk0.j<x> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<ConfirmResourceWrapper> jVar4, tk0.j<BookingConfirmResourceWrapper> jVar5, tk0.j<AddOnSummaryResourceWrapper> jVar6, tk0.j<DineDateTimeResourceWrapper> jVar7, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar8, tk0.j<DineBookingManager> jVar9, tk0.j<BookingConfirmNavigator> jVar10, tk0.j<SpecialRequestStoreHelper> jVar11, tk0.j<DineItineraryCacheManager> jVar12, tk0.j<DineAnalyticsHelper> jVar13, tk0.j<ConfirmSessionProvider> jVar14, tk0.j<com.disney.wdpro.commons.monitor.l> jVar15, tk0.j<RemoteConfiguration> jVar16, tk0.j<com.disney.wdpro.commons.utils.a> jVar17, tk0.j<DineCrashHelper> jVar18, tk0.j<DineReservationOrchestrationManager> jVar19, tk0.j<PaymentDpayUtils> jVar20, tk0.j<DineConfiguration> jVar21, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar22, tk0.j<BookingErrorMessageHandler> jVar23, tk0.j<ReservationDetailManager> jVar24, tk0.j<Context> jVar25) {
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

    public static BookingConfirmViewModel_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<x> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<ConfirmResourceWrapper> jVar4, tk0.j<BookingConfirmResourceWrapper> jVar5, tk0.j<AddOnSummaryResourceWrapper> jVar6, tk0.j<DineDateTimeResourceWrapper> jVar7, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar8, tk0.j<DineBookingManager> jVar9, tk0.j<BookingConfirmNavigator> jVar10, tk0.j<SpecialRequestStoreHelper> jVar11, tk0.j<DineItineraryCacheManager> jVar12, tk0.j<DineAnalyticsHelper> jVar13, tk0.j<ConfirmSessionProvider> jVar14, tk0.j<com.disney.wdpro.commons.monitor.l> jVar15, tk0.j<RemoteConfiguration> jVar16, tk0.j<com.disney.wdpro.commons.utils.a> jVar17, tk0.j<DineCrashHelper> jVar18, tk0.j<DineReservationOrchestrationManager> jVar19, tk0.j<PaymentDpayUtils> jVar20, tk0.j<DineConfiguration> jVar21, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar22, tk0.j<BookingErrorMessageHandler> jVar23, tk0.j<ReservationDetailManager> jVar24, tk0.j<Context> jVar25) {
        return new BookingConfirmViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25);
    }

    public static BookingConfirmViewModel newInstance(StickyEventBus stickyEventBus, x xVar, ProfileManager profileManager, ConfirmResourceWrapper confirmResourceWrapper, BookingConfirmResourceWrapper bookingConfirmResourceWrapper, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, com.disney.wdpro.facilityui.manager.i iVar, DineBookingManager dineBookingManager, BookingConfirmNavigator bookingConfirmNavigator, SpecialRequestStoreHelper specialRequestStoreHelper, DineItineraryCacheManager dineItineraryCacheManager, DineAnalyticsHelper dineAnalyticsHelper, ConfirmSessionProvider confirmSessionProvider, com.disney.wdpro.commons.monitor.l lVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, DineCrashHelper dineCrashHelper, DineReservationOrchestrationManager dineReservationOrchestrationManager, PaymentDpayUtils paymentDpayUtils, DineConfiguration dineConfiguration, com.disney.wdpro.httpclient.authentication.f fVar, BookingErrorMessageHandler bookingErrorMessageHandler, ReservationDetailManager reservationDetailManager, Context context) {
        return new BookingConfirmViewModel(stickyEventBus, xVar, profileManager, confirmResourceWrapper, bookingConfirmResourceWrapper, addOnSummaryResourceWrapper, dineDateTimeResourceWrapper, iVar, dineBookingManager, bookingConfirmNavigator, specialRequestStoreHelper, dineItineraryCacheManager, dineAnalyticsHelper, confirmSessionProvider, lVar, remoteConfiguration, aVar, dineCrashHelper, dineReservationOrchestrationManager, paymentDpayUtils, dineConfiguration, fVar, bookingErrorMessageHandler, reservationDetailManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmViewModel m146get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (x) this.timeProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ConfirmResourceWrapper) this.resourceWrapperProvider.get(), (BookingConfirmResourceWrapper) this.bookingConfirmResourceWrapperProvider.get(), (AddOnSummaryResourceWrapper) this.addOnSummaryResourceWrapperProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (com.disney.wdpro.facilityui.manager.i) this.facetCategoryConfigProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (BookingConfirmNavigator) this.navigatorProvider.get(), (SpecialRequestStoreHelper) this.specialRequestStoreHelperProvider.get(), (DineItineraryCacheManager) this.itineraryCacheManagerProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (DineReservationOrchestrationManager) this.dineReservationOrchestrationManagerProvider.get(), (PaymentDpayUtils) this.paymentDpayUtilsProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (ReservationDetailManager) this.reservationDetailManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
