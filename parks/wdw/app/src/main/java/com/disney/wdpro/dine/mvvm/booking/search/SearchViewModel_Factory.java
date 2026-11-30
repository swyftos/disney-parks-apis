package com.disney.wdpro.dine.mvvm.booking.search;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.cms.GlobalResourceManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes33.dex */
public final class SearchViewModel_Factory implements jm0.e<SearchViewModel> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final jm0.j<DineBookingManager> dineBookingManagerProvider;
    private final jm0.j<DineConfiguration> dineConfigurationProvider;
    private final jm0.j<DineCrashHelper> dineCrashHelperProvider;
    private final jm0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<SearchNavigateActions> navigateActionsProvider;
    private final jm0.j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<SearchResourceWrapper> resourceWrapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> syncFacilityManagerProvider;
    private final jm0.j<x> timeProvider;

    private SearchViewModel_Factory(jm0.j<StickyEventBus> jVar, jm0.j<x> jVar2, jm0.j<DineBookingManager> jVar3, jm0.j<DineFacilityManager> jVar4, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar5, jm0.j<SearchResourceWrapper> jVar6, jm0.j<DineConfiguration> jVar7, jm0.j<SearchNavigateActions> jVar8, jm0.j<OrderCreatorOrchestrator> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11, jm0.j<AuthenticationManager> jVar12, jm0.j<DineAnalyticsHelper> jVar13, jm0.j<DineCrashHelper> jVar14, jm0.j<GlobalResourceManager> jVar15, jm0.j<BookingErrorMessageHandler> jVar16) {
        this.busProvider = jVar;
        this.timeProvider = jVar2;
        this.dineBookingManagerProvider = jVar3;
        this.dineFacilityManagerProvider = jVar4;
        this.syncFacilityManagerProvider = jVar5;
        this.resourceWrapperProvider = jVar6;
        this.dineConfigurationProvider = jVar7;
        this.navigateActionsProvider = jVar8;
        this.orderCreatorProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.dineAnalyticsHelperProvider = jVar13;
        this.dineCrashHelperProvider = jVar14;
        this.globalResourceManagerProvider = jVar15;
        this.bookingErrorMessageHandlerProvider = jVar16;
    }

    public static SearchViewModel_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<x> jVar2, jm0.j<DineBookingManager> jVar3, jm0.j<DineFacilityManager> jVar4, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar5, jm0.j<SearchResourceWrapper> jVar6, jm0.j<DineConfiguration> jVar7, jm0.j<SearchNavigateActions> jVar8, jm0.j<OrderCreatorOrchestrator> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11, jm0.j<AuthenticationManager> jVar12, jm0.j<DineAnalyticsHelper> jVar13, jm0.j<DineCrashHelper> jVar14, jm0.j<GlobalResourceManager> jVar15, jm0.j<BookingErrorMessageHandler> jVar16) {
        return new SearchViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static SearchViewModel newInstance(StickyEventBus stickyEventBus, x xVar, DineBookingManager dineBookingManager, DineFacilityManager dineFacilityManager, com.disney.wdpro.facilityui.manager.p pVar, SearchResourceWrapper searchResourceWrapper, DineConfiguration dineConfiguration, SearchNavigateActions searchNavigateActions, OrderCreatorOrchestrator orderCreatorOrchestrator, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, DineAnalyticsHelper dineAnalyticsHelper, DineCrashHelper dineCrashHelper, GlobalResourceManager globalResourceManager, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new SearchViewModel(stickyEventBus, xVar, dineBookingManager, dineFacilityManager, pVar, searchResourceWrapper, dineConfiguration, searchNavigateActions, orderCreatorOrchestrator, remoteConfiguration, aVar, authenticationManager, dineAnalyticsHelper, dineCrashHelper, globalResourceManager, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchViewModel m247get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (x) this.timeProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.syncFacilityManagerProvider.get(), (SearchResourceWrapper) this.resourceWrapperProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (SearchNavigateActions) this.navigateActionsProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
