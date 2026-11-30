package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideConflictResolutionNavigator$dine_ui_releaseFactory implements e<ConflictResolutionNavigator> {
    private final j<ModifyReservationActivityNavigator> modifyFlowNavigatorProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideConflictResolutionNavigator$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        this.module = modifyReservationActivityModule;
        this.modifyFlowNavigatorProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideConflictResolutionNavigator$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        return new ModifyReservationActivityModule_ProvideConflictResolutionNavigator$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static ConflictResolutionNavigator provideConflictResolutionNavigator$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, ModifyReservationActivityNavigator modifyReservationActivityNavigator) {
        return (ConflictResolutionNavigator) i.e(modifyReservationActivityModule.provideConflictResolutionNavigator$dine_ui_release(modifyReservationActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionNavigator m324get() {
        return provideConflictResolutionNavigator$dine_ui_release(this.module, (ModifyReservationActivityNavigator) this.modifyFlowNavigatorProvider.get());
    }
}
