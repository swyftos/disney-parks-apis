package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMediaStoryFragment_MembersInjector implements sk0.b<MobileOrderHomeMediaStoryFragment> {
    private final j<k<MobileOrderHomeMediaStoryViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeMediaStoryFragment_MembersInjector(j<k<MobileOrderHomeMediaStoryViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderHomeMediaStoryFragment> create(j<k<MobileOrderHomeMediaStoryViewModel>> jVar) {
        return new MobileOrderHomeMediaStoryFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, k<MobileOrderHomeMediaStoryViewModel> kVar) {
        mobileOrderHomeMediaStoryFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment) {
        injectViewModelFactory(mobileOrderHomeMediaStoryFragment, (k) this.viewModelFactoryProvider.get());
    }
}
