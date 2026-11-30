package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_Companion_ProvideStepperListenerFactory implements e<StepperNumberPickerViewBinder.ClickListener> {
    private final j<k<ModifyReservationViewModel>> factoryProvider;
    private final j<ModifyReservationFragment> fragmentProvider;

    private ModifyReservationModule_Companion_ProvideStepperListenerFactory(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyReservationModule_Companion_ProvideStepperListenerFactory create(j<ModifyReservationFragment> jVar, j<k<ModifyReservationViewModel>> jVar2) {
        return new ModifyReservationModule_Companion_ProvideStepperListenerFactory(jVar, jVar2);
    }

    public static StepperNumberPickerViewBinder.ClickListener provideStepperListener(ModifyReservationFragment modifyReservationFragment, k<ModifyReservationViewModel> kVar) {
        return (StepperNumberPickerViewBinder.ClickListener) i.e(ModifyReservationModule.INSTANCE.provideStepperListener(modifyReservationFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StepperNumberPickerViewBinder.ClickListener m356get() {
        return provideStepperListener((ModifyReservationFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
