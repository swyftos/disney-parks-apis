package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityNavigator;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceNavigator;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationActivityModule_ProvideConflictExperienceNavigator$dine_ui_releaseFactory implements e<ConflictExperienceNavigator> {
    private final j<ModifyReservationActivityNavigator> modifyFlowNavigatorProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideConflictExperienceNavigator$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        this.module = modifyReservationActivityModule;
        this.modifyFlowNavigatorProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideConflictExperienceNavigator$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        return new ModifyReservationActivityModule_ProvideConflictExperienceNavigator$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static ConflictExperienceNavigator provideConflictExperienceNavigator$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, ModifyReservationActivityNavigator modifyReservationActivityNavigator) {
        return (ConflictExperienceNavigator) i.e(modifyReservationActivityModule.provideConflictExperienceNavigator$dine_ui_release(modifyReservationActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictExperienceNavigator m388get() {
        return provideConflictExperienceNavigator$dine_ui_release(this.module, (ModifyReservationActivityNavigator) this.modifyFlowNavigatorProvider.get());
    }
}
