package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class StepperNumberPickerViewBinder_Factory implements e<StepperNumberPickerViewBinder> {
    private final j<StepperNumberPickerViewBinder.ClickListener> listenerProvider;

    private StepperNumberPickerViewBinder_Factory(j<StepperNumberPickerViewBinder.ClickListener> jVar) {
        this.listenerProvider = jVar;
    }

    public static StepperNumberPickerViewBinder_Factory create(j<StepperNumberPickerViewBinder.ClickListener> jVar) {
        return new StepperNumberPickerViewBinder_Factory(jVar);
    }

    public static StepperNumberPickerViewBinder newInstance(StepperNumberPickerViewBinder.ClickListener clickListener) {
        return new StepperNumberPickerViewBinder(clickListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StepperNumberPickerViewBinder m250get() {
        return newInstance((StepperNumberPickerViewBinder.ClickListener) this.listenerProvider.get());
    }
}
