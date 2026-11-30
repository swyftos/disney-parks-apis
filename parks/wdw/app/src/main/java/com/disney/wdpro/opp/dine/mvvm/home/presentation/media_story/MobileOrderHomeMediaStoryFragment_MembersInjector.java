package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeMediaStoryFragment_MembersInjector implements im0.b<MobileOrderHomeMediaStoryFragment> {
    private final j<k<MobileOrderHomeMediaStoryViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeMediaStoryFragment_MembersInjector(j<k<MobileOrderHomeMediaStoryViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderHomeMediaStoryFragment> create(j<k<MobileOrderHomeMediaStoryViewModel>> jVar) {
        return new MobileOrderHomeMediaStoryFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment, k<MobileOrderHomeMediaStoryViewModel> kVar) {
        mobileOrderHomeMediaStoryFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeMediaStoryFragment mobileOrderHomeMediaStoryFragment) {
        injectViewModelFactory(mobileOrderHomeMediaStoryFragment, (k) this.viewModelFactoryProvider.get());
    }
}
