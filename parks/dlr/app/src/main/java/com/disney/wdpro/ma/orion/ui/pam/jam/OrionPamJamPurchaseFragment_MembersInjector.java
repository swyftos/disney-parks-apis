package com.disney.wdpro.ma.orion.ui.pam.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragment_MembersInjector implements sk0.b<OrionPamJamPurchaseFragment> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAViewModelFactory<OrionPamJamPurchaseViewModel>> viewModelFactoryProvider;

    private OrionPamJamPurchaseFragment_MembersInjector(j<MAViewModelFactory<OrionPamJamPurchaseViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.accessibilityManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static sk0.b<OrionPamJamPurchaseFragment> create(j<MAViewModelFactory<OrionPamJamPurchaseViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        return new OrionPamJamPurchaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAccessibilityManager(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionPamJamPurchaseFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectCrashHelper(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment, o oVar) {
        orionPamJamPurchaseFragment.crashHelper = oVar;
    }

    public static void injectHeaderHelper(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment, MAHeaderHelper mAHeaderHelper) {
        orionPamJamPurchaseFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment, MAViewModelFactory<OrionPamJamPurchaseViewModel> mAViewModelFactory) {
        orionPamJamPurchaseFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPamJamPurchaseFragment orionPamJamPurchaseFragment) {
        injectViewModelFactory(orionPamJamPurchaseFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionPamJamPurchaseFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectAccessibilityManager(orionPamJamPurchaseFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(orionPamJamPurchaseFragment, (o) this.crashHelperProvider.get());
    }
}
