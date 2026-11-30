package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationActivityModule_ProvideConflictExperienceResourceWrapperFactory implements e<ConflictExperienceResourceWrapper> {
    private final j<ConflictExperienceResourceWrapperImpl> implProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideConflictExperienceResourceWrapperFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ConflictExperienceResourceWrapperImpl> jVar) {
        this.module = modifyReservationActivityModule;
        this.implProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideConflictExperienceResourceWrapperFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ConflictExperienceResourceWrapperImpl> jVar) {
        return new ModifyReservationActivityModule_ProvideConflictExperienceResourceWrapperFactory(modifyReservationActivityModule, jVar);
    }

    public static ConflictExperienceResourceWrapper provideConflictExperienceResourceWrapper(ModifyReservationActivityModule modifyReservationActivityModule, ConflictExperienceResourceWrapperImpl conflictExperienceResourceWrapperImpl) {
        return (ConflictExperienceResourceWrapper) i.e(modifyReservationActivityModule.provideConflictExperienceResourceWrapper(conflictExperienceResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictExperienceResourceWrapper m389get() {
        return provideConflictExperienceResourceWrapper(this.module, (ConflictExperienceResourceWrapperImpl) this.implProvider.get());
    }
}
