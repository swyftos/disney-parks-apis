package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.facilityui.manager.n;
import com.google.common.base.p;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineRestaurantDetailViewModel_Factory implements tk0.e<DineRestaurantDetailViewModel> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<FacilityFacetHelper> dineFacilityFacetHelperProvider;
    private final tk0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final tk0.j<p<ModifySession.ModifySessionProvider>> modifySessionProvider;
    private final tk0.j<RestaurantDetailNavigator> navigatorProvider;
    private final tk0.j<OrderCreatorOrchestrator> orderCreatorOrchestratorProvider;
    private final tk0.j<RestaurantDetailResourceWrapper> resourceWrapperProvider;
    private final tk0.j<n> syncFacilityManagerProvider;
    private final tk0.j<x> timeProvider;

    private DineRestaurantDetailViewModel_Factory(tk0.j<StickyEventBus> jVar, tk0.j<RestaurantDetailResourceWrapper> jVar2, tk0.j<x> jVar3, tk0.j<DineFacilityManager> jVar4, tk0.j<FacilityFacetHelper> jVar5, tk0.j<OrderCreatorOrchestrator> jVar6, tk0.j<RestaurantDetailNavigator> jVar7, tk0.j<DineAnalyticsHelper> jVar8, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar9, tk0.j<n> jVar10, tk0.j<BookingErrorMessageHandler> jVar11, tk0.j<p<ModifySession.ModifySessionProvider>> jVar12) {
        this.busProvider = jVar;
        this.resourceWrapperProvider = jVar2;
        this.timeProvider = jVar3;
        this.dineFacilityManagerProvider = jVar4;
        this.dineFacilityFacetHelperProvider = jVar5;
        this.orderCreatorOrchestratorProvider = jVar6;
        this.navigatorProvider = jVar7;
        this.dineAnalyticsHelperProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.syncFacilityManagerProvider = jVar10;
        this.bookingErrorMessageHandlerProvider = jVar11;
        this.modifySessionProvider = jVar12;
    }

    public static DineRestaurantDetailViewModel_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<RestaurantDetailResourceWrapper> jVar2, tk0.j<x> jVar3, tk0.j<DineFacilityManager> jVar4, tk0.j<FacilityFacetHelper> jVar5, tk0.j<OrderCreatorOrchestrator> jVar6, tk0.j<RestaurantDetailNavigator> jVar7, tk0.j<DineAnalyticsHelper> jVar8, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar9, tk0.j<n> jVar10, tk0.j<BookingErrorMessageHandler> jVar11, tk0.j<p<ModifySession.ModifySessionProvider>> jVar12) {
        return new DineRestaurantDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static DineRestaurantDetailViewModel newInstance(StickyEventBus stickyEventBus, RestaurantDetailResourceWrapper restaurantDetailResourceWrapper, x xVar, DineFacilityManager dineFacilityManager, FacilityFacetHelper facilityFacetHelper, OrderCreatorOrchestrator orderCreatorOrchestrator, RestaurantDetailNavigator restaurantDetailNavigator, DineAnalyticsHelper dineAnalyticsHelper, com.disney.wdpro.httpclient.authentication.f fVar, n nVar, BookingErrorMessageHandler bookingErrorMessageHandler, p<ModifySession.ModifySessionProvider> pVar) {
        return new DineRestaurantDetailViewModel(stickyEventBus, restaurantDetailResourceWrapper, xVar, dineFacilityManager, facilityFacetHelper, orderCreatorOrchestrator, restaurantDetailNavigator, dineAnalyticsHelper, fVar, nVar, bookingErrorMessageHandler, pVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineRestaurantDetailViewModel m438get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (RestaurantDetailResourceWrapper) this.resourceWrapperProvider.get(), (x) this.timeProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (FacilityFacetHelper) this.dineFacilityFacetHelperProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorOrchestratorProvider.get(), (RestaurantDetailNavigator) this.navigatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (n) this.syncFacilityManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (p) this.modifySessionProvider.get());
    }
}
