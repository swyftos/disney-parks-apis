package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectFragment_MembersInjector implements sk0.b<OrionGeniePlusParkSelectFragment> {
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<OrionGeniePlusParkSelectViewModel>> viewModelFactoryProvider;

    private OrionGeniePlusParkSelectFragment_MembersInjector(j<MAHeaderHelper> jVar, j<MAViewModelFactory<OrionGeniePlusParkSelectViewModel>> jVar2) {
        this.snowballHeaderHelperProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static sk0.b<OrionGeniePlusParkSelectFragment> create(j<MAHeaderHelper> jVar, j<MAViewModelFactory<OrionGeniePlusParkSelectViewModel>> jVar2) {
        return new OrionGeniePlusParkSelectFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectSnowballHeaderHelper(OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment, MAHeaderHelper mAHeaderHelper) {
        orionGeniePlusParkSelectFragment.snowballHeaderHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment, MAViewModelFactory<OrionGeniePlusParkSelectViewModel> mAViewModelFactory) {
        orionGeniePlusParkSelectFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionGeniePlusParkSelectFragment orionGeniePlusParkSelectFragment) {
        injectSnowballHeaderHelper(orionGeniePlusParkSelectFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        injectViewModelFactory(orionGeniePlusParkSelectFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
