package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationActivityModule_ProvideModifyConfirmResourceWrapperFactory implements e<ModifyConfirmResourceWrapper> {
    private final j<ModifyConfirmResourceWrapperImpl> implProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideModifyConfirmResourceWrapperFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyConfirmResourceWrapperImpl> jVar) {
        this.module = modifyReservationActivityModule;
        this.implProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideModifyConfirmResourceWrapperFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyConfirmResourceWrapperImpl> jVar) {
        return new ModifyReservationActivityModule_ProvideModifyConfirmResourceWrapperFactory(modifyReservationActivityModule, jVar);
    }

    public static ModifyConfirmResourceWrapper provideModifyConfirmResourceWrapper(ModifyReservationActivityModule modifyReservationActivityModule, ModifyConfirmResourceWrapperImpl modifyConfirmResourceWrapperImpl) {
        return (ModifyConfirmResourceWrapper) i.e(modifyReservationActivityModule.provideModifyConfirmResourceWrapper(modifyConfirmResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmResourceWrapper m392get() {
        return provideModifyConfirmResourceWrapper(this.module, (ModifyConfirmResourceWrapperImpl) this.implProvider.get());
    }
}
