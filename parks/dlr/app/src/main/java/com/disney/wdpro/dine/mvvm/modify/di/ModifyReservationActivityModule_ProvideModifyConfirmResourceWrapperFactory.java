package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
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
    public ModifyConfirmResourceWrapper m326get() {
        return provideModifyConfirmResourceWrapper(this.module, (ModifyConfirmResourceWrapperImpl) this.implProvider.get());
    }
}
