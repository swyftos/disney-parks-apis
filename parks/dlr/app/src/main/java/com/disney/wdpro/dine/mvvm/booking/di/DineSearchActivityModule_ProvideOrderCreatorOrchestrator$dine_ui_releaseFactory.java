package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_ProvideOrderCreatorOrchestrator$dine_ui_releaseFactory implements e<OrderCreatorOrchestrator> {
    private final DineSearchActivityModule module;
    private final j<OrderCreatorOrchestratorBookingFlow> orderCreatorOrchestratorBookingFlowProvider;

    private DineSearchActivityModule_ProvideOrderCreatorOrchestrator$dine_ui_releaseFactory(DineSearchActivityModule dineSearchActivityModule, j<OrderCreatorOrchestratorBookingFlow> jVar) {
        this.module = dineSearchActivityModule;
        this.orderCreatorOrchestratorBookingFlowProvider = jVar;
    }

    public static DineSearchActivityModule_ProvideOrderCreatorOrchestrator$dine_ui_releaseFactory create(DineSearchActivityModule dineSearchActivityModule, j<OrderCreatorOrchestratorBookingFlow> jVar) {
        return new DineSearchActivityModule_ProvideOrderCreatorOrchestrator$dine_ui_releaseFactory(dineSearchActivityModule, jVar);
    }

    public static OrderCreatorOrchestrator provideOrderCreatorOrchestrator$dine_ui_release(DineSearchActivityModule dineSearchActivityModule, OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow) {
        return (OrderCreatorOrchestrator) i.e(dineSearchActivityModule.provideOrderCreatorOrchestrator$dine_ui_release(orderCreatorOrchestratorBookingFlow));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderCreatorOrchestrator m194get() {
        return provideOrderCreatorOrchestrator$dine_ui_release(this.module, (OrderCreatorOrchestratorBookingFlow) this.orderCreatorOrchestratorBookingFlowProvider.get());
    }
}
