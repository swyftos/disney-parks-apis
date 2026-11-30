package com.disney.wdpro.dine.mvvm.modify.search;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationViewModel_Factory implements tk0.e<ModifyReservationViewModel> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<DineBookingManager> dineBookingManagerProvider;
    private final tk0.j<DineCrashHelper> dineCrashHelperProvider;
    private final tk0.j<DineSearchCalendarManager> dineSearchCalendarManagerProvider;
    private final tk0.j<ModifySession.ModifySessionProvider> modifySessionProvider;
    private final tk0.j<ModifyReservationFlowNavigator> navigatorProvider;
    private final tk0.j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<ModifyResources> resourcesProvider;
    private final tk0.j<x> timeProvider;

    private ModifyReservationViewModel_Factory(tk0.j<x> jVar, tk0.j<DineBookingManager> jVar2, tk0.j<ModifyResources> jVar3, tk0.j<ModifyReservationFlowNavigator> jVar4, tk0.j<DineAnalyticsHelper> jVar5, tk0.j<OrderCreatorOrchestrator> jVar6, tk0.j<RemoteConfiguration> jVar7, tk0.j<com.disney.wdpro.commons.utils.a> jVar8, tk0.j<ModifySession.ModifySessionProvider> jVar9, tk0.j<DineSearchCalendarManager> jVar10, tk0.j<DineCrashHelper> jVar11, tk0.j<BookingErrorMessageHandler> jVar12) {
        this.timeProvider = jVar;
        this.dineBookingManagerProvider = jVar2;
        this.resourcesProvider = jVar3;
        this.navigatorProvider = jVar4;
        this.dineAnalyticsHelperProvider = jVar5;
        this.orderCreatorProvider = jVar6;
        this.remoteConfigurationProvider = jVar7;
        this.appVersionUtilsProvider = jVar8;
        this.modifySessionProvider = jVar9;
        this.dineSearchCalendarManagerProvider = jVar10;
        this.dineCrashHelperProvider = jVar11;
        this.bookingErrorMessageHandlerProvider = jVar12;
    }

    public static ModifyReservationViewModel_Factory create(tk0.j<x> jVar, tk0.j<DineBookingManager> jVar2, tk0.j<ModifyResources> jVar3, tk0.j<ModifyReservationFlowNavigator> jVar4, tk0.j<DineAnalyticsHelper> jVar5, tk0.j<OrderCreatorOrchestrator> jVar6, tk0.j<RemoteConfiguration> jVar7, tk0.j<com.disney.wdpro.commons.utils.a> jVar8, tk0.j<ModifySession.ModifySessionProvider> jVar9, tk0.j<DineSearchCalendarManager> jVar10, tk0.j<DineCrashHelper> jVar11, tk0.j<BookingErrorMessageHandler> jVar12) {
        return new ModifyReservationViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static ModifyReservationViewModel newInstance(x xVar, DineBookingManager dineBookingManager, ModifyResources modifyResources, ModifyReservationFlowNavigator modifyReservationFlowNavigator, DineAnalyticsHelper dineAnalyticsHelper, OrderCreatorOrchestrator orderCreatorOrchestrator, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ModifySession.ModifySessionProvider modifySessionProvider, DineSearchCalendarManager dineSearchCalendarManager, DineCrashHelper dineCrashHelper, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new ModifyReservationViewModel(xVar, dineBookingManager, modifyResources, modifyReservationFlowNavigator, dineAnalyticsHelper, orderCreatorOrchestrator, remoteConfiguration, aVar, modifySessionProvider, dineSearchCalendarManager, dineCrashHelper, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationViewModel m353get() {
        return newInstance((x) this.timeProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (ModifyResources) this.resourcesProvider.get(), (ModifyReservationFlowNavigator) this.navigatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ModifySession.ModifySessionProvider) this.modifySessionProvider.get(), (DineSearchCalendarManager) this.dineSearchCalendarManagerProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
