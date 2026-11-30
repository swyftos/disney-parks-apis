package com.disney.wdpro.dine.mvvm.modify.addon;

import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityResources;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastViewModel_Factory implements tk0.e<AddOnNotSoFastViewModel> {
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<ModifyReservationActivityResources> modifyReservationActivityResourcesProvider;
    private final j<ModifySession.ModifySessionProvider> modifySessionProvider;
    private final j<AddOnNotSoFastNavigator> navigatorProvider;
    private final j<OrderCreatorOrchestrator> orderCreatorProvider;

    private AddOnNotSoFastViewModel_Factory(j<AddOnNotSoFastNavigator> jVar, j<OrderCreatorOrchestrator> jVar2, j<ModifyReservationActivityResources> jVar3, j<DineAnalyticsHelper> jVar4, j<BookingErrorMessageHandler> jVar5, j<ModifySession.ModifySessionProvider> jVar6) {
        this.navigatorProvider = jVar;
        this.orderCreatorProvider = jVar2;
        this.modifyReservationActivityResourcesProvider = jVar3;
        this.dineAnalyticsHelperProvider = jVar4;
        this.bookingErrorMessageHandlerProvider = jVar5;
        this.modifySessionProvider = jVar6;
    }

    public static AddOnNotSoFastViewModel_Factory create(j<AddOnNotSoFastNavigator> jVar, j<OrderCreatorOrchestrator> jVar2, j<ModifyReservationActivityResources> jVar3, j<DineAnalyticsHelper> jVar4, j<BookingErrorMessageHandler> jVar5, j<ModifySession.ModifySessionProvider> jVar6) {
        return new AddOnNotSoFastViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static AddOnNotSoFastViewModel newInstance(AddOnNotSoFastNavigator addOnNotSoFastNavigator, OrderCreatorOrchestrator orderCreatorOrchestrator, ModifyReservationActivityResources modifyReservationActivityResources, DineAnalyticsHelper dineAnalyticsHelper, BookingErrorMessageHandler bookingErrorMessageHandler, ModifySession.ModifySessionProvider modifySessionProvider) {
        return new AddOnNotSoFastViewModel(addOnNotSoFastNavigator, orderCreatorOrchestrator, modifyReservationActivityResources, dineAnalyticsHelper, bookingErrorMessageHandler, modifySessionProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNotSoFastViewModel m290get() {
        return newInstance((AddOnNotSoFastNavigator) this.navigatorProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (ModifyReservationActivityResources) this.modifyReservationActivityResourcesProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (ModifySession.ModifySessionProvider) this.modifySessionProvider.get());
    }
}
