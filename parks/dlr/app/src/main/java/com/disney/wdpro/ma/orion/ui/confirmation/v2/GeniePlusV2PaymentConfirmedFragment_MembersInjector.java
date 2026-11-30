package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GeniePlusV2PaymentConfirmedFragment_MembersInjector implements sk0.b<GeniePlusV2PaymentConfirmedFragment> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel>> viewModelFactoryProvider;

    private GeniePlusV2PaymentConfirmedFragment_MembersInjector(j<MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.accessibilityManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static sk0.b<GeniePlusV2PaymentConfirmedFragment> create(j<MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        return new GeniePlusV2PaymentConfirmedFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAccessibilityManager(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, MAAccessibilityManager mAAccessibilityManager) {
        geniePlusV2PaymentConfirmedFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectCrashHelper(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, o oVar) {
        geniePlusV2PaymentConfirmedFragment.crashHelper = oVar;
    }

    public static void injectHeaderHelper(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, MAHeaderHelper mAHeaderHelper) {
        geniePlusV2PaymentConfirmedFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment, MAViewModelFactory<GeniePlusV2PaymentConfirmedViewModel> mAViewModelFactory) {
        geniePlusV2PaymentConfirmedFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(GeniePlusV2PaymentConfirmedFragment geniePlusV2PaymentConfirmedFragment) {
        injectViewModelFactory(geniePlusV2PaymentConfirmedFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(geniePlusV2PaymentConfirmedFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectAccessibilityManager(geniePlusV2PaymentConfirmedFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(geniePlusV2PaymentConfirmedFragment, (o) this.crashHelperProvider.get());
    }
}
