package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public OrderCreatorOrchestrator m175get() {
        return provideOrderCreatorOrchestrator(this.module, (OrderCreatorOrchestratorBookingFlow) this.orderCreatorOrchestratorBookingFlowProvider.get());
    }
}
