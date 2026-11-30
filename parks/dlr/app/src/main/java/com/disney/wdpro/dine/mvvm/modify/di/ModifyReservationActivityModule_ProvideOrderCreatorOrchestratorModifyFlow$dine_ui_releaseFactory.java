package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.order.OrderCreatorOrchestratorModifyFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideOrderCreatorOrchestratorModifyFlow$dine_ui_releaseFactory implements e<OrderCreatorOrchestrator> {
    private final j<OrderCreatorOrchestratorModifyFlow> conflictResolutionOrderCreatorModifyFlowProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideOrderCreatorOrchestratorModifyFlow$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<OrderCreatorOrchestratorModifyFlow> jVar) {
        this.module = modifyReservationActivityModule;
        this.conflictResolutionOrderCreatorModifyFlowProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideOrderCreatorOrchestratorModifyFlow$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<OrderCreatorOrchestratorModifyFlow> jVar) {
        return new ModifyReservationActivityModule_ProvideOrderCreatorOrchestratorModifyFlow$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static OrderCreatorOrchestrator provideOrderCreatorOrchestratorModifyFlow$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, OrderCreatorOrchestratorModifyFlow orderCreatorOrchestratorModifyFlow) {
        return (OrderCreatorOrchestrator) i.e(modifyReservationActivityModule.provideOrderCreatorOrchestratorModifyFlow$dine_ui_release(orderCreatorOrchestratorModifyFlow));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderCreatorOrchestrator m327get() {
        return provideOrderCreatorOrchestratorModifyFlow$dine_ui_release(this.module, (OrderCreatorOrchestratorModifyFlow) this.conflictResolutionOrderCreatorModifyFlowProvider.get());
    }
}
