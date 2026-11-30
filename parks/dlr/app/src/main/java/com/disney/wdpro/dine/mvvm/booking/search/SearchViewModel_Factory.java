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
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SearchViewModel_Factory implements tk0.e<SearchViewModel> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<DineBookingManager> dineBookingManagerProvider;
    private final tk0.j<DineConfiguration> dineConfigurationProvider;
    private final tk0.j<DineCrashHelper> dineCrashHelperProvider;
    private final tk0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final tk0.j<SearchNavigateActions> navigateActionsProvider;
    private final tk0.j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<SearchResourceWrapper> resourceWrapperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;
    private final tk0.j<x> timeProvider;

    private SearchViewModel_Factory(tk0.j<StickyEventBus> jVar, tk0.j<x> jVar2, tk0.j<DineBookingManager> jVar3, tk0.j<DineFacilityManager> jVar4, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar5, tk0.j<SearchResourceWrapper> jVar6, tk0.j<DineConfiguration> jVar7, tk0.j<SearchNavigateActions> jVar8, tk0.j<OrderCreatorOrchestrator> jVar9, tk0.j<RemoteConfiguration> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar12, tk0.j<DineAnalyticsHelper> jVar13, tk0.j<DineCrashHelper> jVar14, tk0.j<GlobalResourceManager> jVar15, tk0.j<BookingErrorMessageHandler> jVar16) {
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

    public static SearchViewModel_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<x> jVar2, tk0.j<DineBookingManager> jVar3, tk0.j<DineFacilityManager> jVar4, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar5, tk0.j<SearchResourceWrapper> jVar6, tk0.j<DineConfiguration> jVar7, tk0.j<SearchNavigateActions> jVar8, tk0.j<OrderCreatorOrchestrator> jVar9, tk0.j<RemoteConfiguration> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar12, tk0.j<DineAnalyticsHelper> jVar13, tk0.j<DineCrashHelper> jVar14, tk0.j<GlobalResourceManager> jVar15, tk0.j<BookingErrorMessageHandler> jVar16) {
        return new SearchViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static SearchViewModel newInstance(StickyEventBus stickyEventBus, x xVar, DineBookingManager dineBookingManager, DineFacilityManager dineFacilityManager, com.disney.wdpro.facilityui.manager.n nVar, SearchResourceWrapper searchResourceWrapper, DineConfiguration dineConfiguration, SearchNavigateActions searchNavigateActions, OrderCreatorOrchestrator orderCreatorOrchestrator, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, DineAnalyticsHelper dineAnalyticsHelper, DineCrashHelper dineCrashHelper, GlobalResourceManager globalResourceManager, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new SearchViewModel(stickyEventBus, xVar, dineBookingManager, dineFacilityManager, nVar, searchResourceWrapper, dineConfiguration, searchNavigateActions, orderCreatorOrchestrator, remoteConfiguration, aVar, fVar, dineAnalyticsHelper, dineCrashHelper, globalResourceManager, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchViewModel m202get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (x) this.timeProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (SearchResourceWrapper) this.resourceWrapperProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (SearchNavigateActions) this.navigateActionsProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
