package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityNavigator;
import com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideAddOnNotSoFastNavigator$dine_ui_releaseFactory implements e<AddOnNotSoFastNavigator> {
    private final ModifyReservationActivityModule module;
    private final j<ModifyReservationActivityNavigator> navigatorProvider;

    private ModifyReservationActivityModule_ProvideAddOnNotSoFastNavigator$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        this.module = modifyReservationActivityModule;
        this.navigatorProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideAddOnNotSoFastNavigator$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<ModifyReservationActivityNavigator> jVar) {
        return new ModifyReservationActivityModule_ProvideAddOnNotSoFastNavigator$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static AddOnNotSoFastNavigator provideAddOnNotSoFastNavigator$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, ModifyReservationActivityNavigator modifyReservationActivityNavigator) {
        return (AddOnNotSoFastNavigator) i.e(modifyReservationActivityModule.provideAddOnNotSoFastNavigator$dine_ui_release(modifyReservationActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNotSoFastNavigator m321get() {
        return provideAddOnNotSoFastNavigator$dine_ui_release(this.module, (ModifyReservationActivityNavigator) this.navigatorProvider.get());
    }
}
