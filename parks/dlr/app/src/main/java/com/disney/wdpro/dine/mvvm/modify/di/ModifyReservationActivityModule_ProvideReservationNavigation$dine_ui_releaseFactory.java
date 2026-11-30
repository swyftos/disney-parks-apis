package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityNavigator;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideReservationNavigation$dine_ui_releaseFactory implements e<ModifyReservationFlowNavigator> {
    private final ModifyReservationActivityModule module;
    private final j<ModifyReservationActivityNavigator> reservationActivityNavigatorProvider;

    private ModifyReservationActivityModule_ProvideReservationNavigation$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        this.module = modifyReservationActivityModule;
        this.reservationActivityNavigatorProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideReservationNavigation$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        return new ModifyReservationActivityModule_ProvideReservationNavigation$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static ModifyReservationFlowNavigator provideReservationNavigation$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, ModifyReservationActivityNavigator modifyReservationActivityNavigator) {
        return (ModifyReservationFlowNavigator) i.e(modifyReservationActivityModule.provideReservationNavigation$dine_ui_release(modifyReservationActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationFlowNavigator m328get() {
        return provideReservationNavigation$dine_ui_release(this.module, (ModifyReservationActivityNavigator) this.reservationActivityNavigatorProvider.get());
    }
}
