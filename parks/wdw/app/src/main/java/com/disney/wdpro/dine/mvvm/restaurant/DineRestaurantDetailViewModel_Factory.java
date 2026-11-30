package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.p;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes33.dex */
public final class DineRestaurantDetailViewModel_Factory implements jm0.e<DineRestaurantDetailViewModel> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final jm0.j<FacilityFacetHelper> dineFacilityFacetHelperProvider;
    private final jm0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final jm0.j<p<ModifySession.ModifySessionProvider>> modifySessionProvider;
    private final jm0.j<RestaurantDetailNavigator> navigatorProvider;
    private final jm0.j<OrderCreatorOrchestrator> orderCreatorOrchestratorProvider;
    private final jm0.j<RestaurantDetailResourceWrapper> resourceWrapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> syncFacilityManagerProvider;
    private final jm0.j<x> timeProvider;

    private DineRestaurantDetailViewModel_Factory(jm0.j<StickyEventBus> jVar, jm0.j<RestaurantDetailResourceWrapper> jVar2, jm0.j<x> jVar3, jm0.j<DineFacilityManager> jVar4, jm0.j<FacilityFacetHelper> jVar5, jm0.j<OrderCreatorOrchestrator> jVar6, jm0.j<RestaurantDetailNavigator> jVar7, jm0.j<DineAnalyticsHelper> jVar8, jm0.j<AuthenticationManager> jVar9, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar10, jm0.j<BookingErrorMessageHandler> jVar11, jm0.j<p<ModifySession.ModifySessionProvider>> jVar12) {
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

    public static DineRestaurantDetailViewModel_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<RestaurantDetailResourceWrapper> jVar2, jm0.j<x> jVar3, jm0.j<DineFacilityManager> jVar4, jm0.j<FacilityFacetHelper> jVar5, jm0.j<OrderCreatorOrchestrator> jVar6, jm0.j<RestaurantDetailNavigator> jVar7, jm0.j<DineAnalyticsHelper> jVar8, jm0.j<AuthenticationManager> jVar9, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar10, jm0.j<BookingErrorMessageHandler> jVar11, jm0.j<p<ModifySession.ModifySessionProvider>> jVar12) {
        return new DineRestaurantDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static DineRestaurantDetailViewModel newInstance(StickyEventBus stickyEventBus, RestaurantDetailResourceWrapper restaurantDetailResourceWrapper, x xVar, DineFacilityManager dineFacilityManager, FacilityFacetHelper facilityFacetHelper, OrderCreatorOrchestrator orderCreatorOrchestrator, RestaurantDetailNavigator restaurantDetailNavigator, DineAnalyticsHelper dineAnalyticsHelper, AuthenticationManager authenticationManager, com.disney.wdpro.facilityui.manager.p pVar, BookingErrorMessageHandler bookingErrorMessageHandler, p<ModifySession.ModifySessionProvider> pVar2) {
        return new DineRestaurantDetailViewModel(stickyEventBus, restaurantDetailResourceWrapper, xVar, dineFacilityManager, facilityFacetHelper, orderCreatorOrchestrator, restaurantDetailNavigator, dineAnalyticsHelper, authenticationManager, pVar, bookingErrorMessageHandler, pVar2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineRestaurantDetailViewModel m513get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (RestaurantDetailResourceWrapper) this.resourceWrapperProvider.get(), (x) this.timeProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (FacilityFacetHelper) this.dineFacilityFacetHelperProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorOrchestratorProvider.get(), (RestaurantDetailNavigator) this.navigatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.syncFacilityManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (p) this.modifySessionProvider.get());
    }
}
