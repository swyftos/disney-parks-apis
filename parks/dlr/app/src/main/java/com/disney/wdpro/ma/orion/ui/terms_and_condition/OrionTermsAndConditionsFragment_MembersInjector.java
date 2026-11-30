package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragment_MembersInjector implements sk0.b<OrionTermsAndConditionsFragment> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAViewModelFactory<OrionTermsAndConditionsViewModel>> viewModelFactoryProvider;

    private OrionTermsAndConditionsFragment_MembersInjector(j<MAViewModelFactory<OrionTermsAndConditionsViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.accessibilityManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static sk0.b<OrionTermsAndConditionsFragment> create(j<MAViewModelFactory<OrionTermsAndConditionsViewModel>> jVar, j<MAHeaderHelper> jVar2, j<MAAccessibilityManager> jVar3, j<o> jVar4) {
        return new OrionTermsAndConditionsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectAccessibilityManager(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, MAAccessibilityManager mAAccessibilityManager) {
        orionTermsAndConditionsFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void injectCrashHelper(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, o oVar) {
        orionTermsAndConditionsFragment.crashHelper = oVar;
    }

    public static void injectHeaderHelper(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, MAHeaderHelper mAHeaderHelper) {
        orionTermsAndConditionsFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment, MAViewModelFactory<OrionTermsAndConditionsViewModel> mAViewModelFactory) {
        orionTermsAndConditionsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionTermsAndConditionsFragment orionTermsAndConditionsFragment) {
        injectViewModelFactory(orionTermsAndConditionsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(orionTermsAndConditionsFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectAccessibilityManager(orionTermsAndConditionsFragment, (MAAccessibilityManager) this.accessibilityManagerProvider.get());
        injectCrashHelper(orionTermsAndConditionsFragment, (o) this.crashHelperProvider.get());
    }
}
