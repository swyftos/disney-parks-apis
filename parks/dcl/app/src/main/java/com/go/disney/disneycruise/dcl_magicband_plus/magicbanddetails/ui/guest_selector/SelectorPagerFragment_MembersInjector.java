package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class SelectorPagerFragment_MembersInjector implements MembersInjector<SelectorPagerFragment> {
    public static void injectTabConfigurationStrategy(SelectorPagerFragment selectorPagerFragment, TabConfigurationStrategy tabConfigurationStrategy) {
        selectorPagerFragment.tabConfigurationStrategy = tabConfigurationStrategy;
    }

    public static void injectPagerViewModelFactory(SelectorPagerFragment selectorPagerFragment, MAViewModelFactory<SelectorPagerViewModel> mAViewModelFactory) {
        selectorPagerFragment.pagerViewModelFactory = mAViewModelFactory;
    }
}
