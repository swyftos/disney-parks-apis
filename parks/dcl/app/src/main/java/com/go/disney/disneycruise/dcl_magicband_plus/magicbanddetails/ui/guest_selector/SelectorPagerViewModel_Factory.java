package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class SelectorPagerViewModel_Factory implements Factory<SelectorPagerViewModel> {
    @Override // javax.inject.Provider
    public SelectorPagerViewModel get() {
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
