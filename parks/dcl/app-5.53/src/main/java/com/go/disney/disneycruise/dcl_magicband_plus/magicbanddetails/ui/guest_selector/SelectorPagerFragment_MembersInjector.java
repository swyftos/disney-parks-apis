package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SelectorPagerFragment_MembersInjector implements MembersInjector<SelectorPagerFragment> {
    public static void injectTabConfigurationStrategy(SelectorPagerFragment selectorPagerFragment, TabConfigurationStrategy tabConfigurationStrategy) {
        selectorPagerFragment.tabConfigurationStrategy = tabConfigurationStrategy;
    }

    public static void injectPagerViewModelFactory(SelectorPagerFragment selectorPagerFragment, MAViewModelFactory<SelectorPagerViewModel> mAViewModelFactory) {
        selectorPagerFragment.pagerViewModelFactory = mAViewModelFactory;
    }
}
