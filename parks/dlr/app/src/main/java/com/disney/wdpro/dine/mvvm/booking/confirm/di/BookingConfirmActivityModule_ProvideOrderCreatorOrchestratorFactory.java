package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvideOrderCreatorOrchestratorFactory implements e<OrderCreatorOrchestrator> {
    private final BookingConfirmActivityModule module;
    private final j<OrderCreatorOrchestratorBookingFlow> orderCreatorOrchestratorBookingFlowProvider;

    private BookingConfirmActivityModule_ProvideOrderCreatorOrchestratorFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<OrderCreatorOrchestratorBookingFlow> jVar) {
        this.module = bookingConfirmActivityModule;
        this.orderCreatorOrchestratorBookingFlowProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvideOrderCreatorOrchestratorFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<OrderCreatorOrchestratorBookingFlow> jVar) {
        return new BookingConfirmActivityModule_ProvideOrderCreatorOrchestratorFactory(bookingConfirmActivityModule, jVar);
    }

    public static OrderCreatorOrchestrator provideOrderCreatorOrchestrator(BookingConfirmActivityModule bookingConfirmActivityModule, OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow) {
        return (OrderCreatorOrchestrator) i.e(bookingConfirmActivityModule.provideOrderCreatorOrchestrator(orderCreatorOrchestratorBookingFlow));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderCreatorOrchestrator m136get() {
        return provideOrderCreatorOrchestrator(this.module, (OrderCreatorOrchestratorBookingFlow) this.orderCreatorOrchestratorBookingFlowProvider.get());
    }
}
