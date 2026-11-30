package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class StepperNumberPickerAccessibilityViewBinder_Factory implements e<StepperNumberPickerAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final StepperNumberPickerAccessibilityViewBinder_Factory INSTANCE = new StepperNumberPickerAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static StepperNumberPickerAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StepperNumberPickerAccessibilityViewBinder newInstance() {
        return new StepperNumberPickerAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StepperNumberPickerAccessibilityViewBinder m249get() {
        return newInstance();
    }
}
