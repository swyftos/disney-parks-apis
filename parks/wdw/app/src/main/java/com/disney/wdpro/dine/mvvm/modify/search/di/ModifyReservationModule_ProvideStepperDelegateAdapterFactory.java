package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationModule_ProvideStepperDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<StepperNumberPickerAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final j<WiredDelegateAdapter<StepperNumberPickerViewBinder, StepperNumberPickerViewBinder.Model>> delegateAdapterProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvideStepperDelegateAdapterFactory(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<StepperNumberPickerViewBinder, StepperNumberPickerViewBinder.Model>> jVar, j<StepperNumberPickerAccessibilityViewBinder> jVar2) {
        this.module = modifyReservationModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyReservationModule_ProvideStepperDelegateAdapterFactory create(ModifyReservationModule modifyReservationModule, j<WiredDelegateAdapter<StepperNumberPickerViewBinder, StepperNumberPickerViewBinder.Model>> jVar, j<StepperNumberPickerAccessibilityViewBinder> jVar2) {
        return new ModifyReservationModule_ProvideStepperDelegateAdapterFactory(modifyReservationModule, jVar, jVar2);
    }

    public static c<?, ?> provideStepperDelegateAdapter(ModifyReservationModule modifyReservationModule, WiredDelegateAdapter<StepperNumberPickerViewBinder, StepperNumberPickerViewBinder.Model> wiredDelegateAdapter, StepperNumberPickerAccessibilityViewBinder stepperNumberPickerAccessibilityViewBinder) {
        return (c) i.e(modifyReservationModule.provideStepperDelegateAdapter(wiredDelegateAdapter, stepperNumberPickerAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m433get() {
        return provideStepperDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get(), (StepperNumberPickerAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
