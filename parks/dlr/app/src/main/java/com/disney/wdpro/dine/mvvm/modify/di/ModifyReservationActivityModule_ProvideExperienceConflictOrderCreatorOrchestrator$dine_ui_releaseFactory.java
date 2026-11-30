package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.order.ExperienceConflictOrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.order.OrderCreatorOrchestratorModifyFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideExperienceConflictOrderCreatorOrchestrator$dine_ui_releaseFactory implements e<ExperienceConflictOrderCreatorOrchestrator> {
    private final j<OrderCreatorOrchestratorModifyFlow> conflictResolutionOrderCreatorModifyFlowProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideExperienceConflictOrderCreatorOrchestrator$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<OrderCreatorOrchestratorModifyFlow> jVar) {
        this.module = modifyReservationActivityModule;
        this.conflictResolutionOrderCreatorModifyFlowProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideExperienceConflictOrderCreatorOrchestrator$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<OrderCreatorOrchestratorModifyFlow> jVar) {
        return new ModifyReservationActivityModule_ProvideExperienceConflictOrderCreatorOrchestrator$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static ExperienceConflictOrderCreatorOrchestrator provideExperienceConflictOrderCreatorOrchestrator$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, OrderCreatorOrchestratorModifyFlow orderCreatorOrchestratorModifyFlow) {
        return (ExperienceConflictOrderCreatorOrchestrator) i.e(modifyReservationActivityModule.provideExperienceConflictOrderCreatorOrchestrator$dine_ui_release(orderCreatorOrchestratorModifyFlow));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExperienceConflictOrderCreatorOrchestrator m325get() {
        return provideExperienceConflictOrderCreatorOrchestrator$dine_ui_release(this.module, (OrderCreatorOrchestratorModifyFlow) this.conflictResolutionOrderCreatorModifyFlowProvider.get());
    }
}
