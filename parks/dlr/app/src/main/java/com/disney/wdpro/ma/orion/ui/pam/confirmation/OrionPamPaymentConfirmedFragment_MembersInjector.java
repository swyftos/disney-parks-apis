package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragment_MembersInjector implements sk0.b<OrionPamPaymentConfirmedFragment> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAViewModelFactory<OrionPamPaymentConfirmedViewModel>> viewModelFactoryProvider;

    private OrionPamPaymentConfirmedFragment_MembersInjector(j<MAViewModelFactory<OrionPamPaymentConfirmedViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.accessibilityManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static sk0.b<OrionPamPaymentConfirmedFragment> create(j<MAViewModelFactory<OrionPamPaymentConfirmedViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        return new OrionPamPaymentConfirmedFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAccessibilityManager(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionPamPaymentConfirmedFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectCrashHelper(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, o oVar) {
        orionPamPaymentConfirmedFragment.crashHelper = oVar;
    }

    public static void injectHeaderHelper(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, MAHeaderHelper mAHeaderHelper) {
        orionPamPaymentConfirmedFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment, MAViewModelFactory<OrionPamPaymentConfirmedViewModel> mAViewModelFactory) {
        orionPamPaymentConfirmedFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPamPaymentConfirmedFragment orionPamPaymentConfirmedFragment) {
        injectViewModelFactory(orionPamPaymentConfirmedFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionPamPaymentConfirmedFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectAccessibilityManager(orionPamPaymentConfirmedFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(orionPamPaymentConfirmedFragment, (o) this.crashHelperProvider.get());
    }
}
