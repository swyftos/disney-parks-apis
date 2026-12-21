package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SelectorPagerViewModel_Factory implements Factory<SelectorPagerViewModel> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectorPagerViewModel m1020get() {
        return newInstance();
    }

    public static SelectorPagerViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectorPagerViewModel newInstance() {
        return new SelectorPagerViewModel();
    }

    private static final class InstanceHolder {
        static final SelectorPagerViewModel_Factory INSTANCE = new SelectorPagerViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
