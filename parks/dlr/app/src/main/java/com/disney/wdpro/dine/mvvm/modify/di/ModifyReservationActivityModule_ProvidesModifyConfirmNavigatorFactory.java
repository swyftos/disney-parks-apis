package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvidesModifyConfirmNavigatorFactory implements e<ModifyConfirmNavigator> {
    private final j<ModifyConfirmNavigatorImpl> implProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvidesModifyConfirmNavigatorFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyConfirmNavigatorImpl> jVar) {
        this.module = modifyReservationActivityModule;
        this.implProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvidesModifyConfirmNavigatorFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyConfirmNavigatorImpl> jVar) {
        return new ModifyReservationActivityModule_ProvidesModifyConfirmNavigatorFactory(modifyReservationActivityModule, jVar);
    }

    public static ModifyConfirmNavigator providesModifyConfirmNavigator(ModifyReservationActivityModule modifyReservationActivityModule, ModifyConfirmNavigatorImpl modifyConfirmNavigatorImpl) {
        return (ModifyConfirmNavigator) i.e(modifyReservationActivityModule.providesModifyConfirmNavigator(modifyConfirmNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmNavigator m331get() {
        return providesModifyConfirmNavigator(this.module, (ModifyConfirmNavigatorImpl) this.implProvider.get());
    }
}
