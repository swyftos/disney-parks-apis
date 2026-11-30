package com.disney.wdpro.ma.orion.ui.purchase.individual;

import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPurchaseFlowViewModel_Factory implements tk0.e<OrionPurchaseFlowViewModel> {
    private final j<OrionIntroScreenNavigationValidator> introScreenNavigationValidatorProvider;

    private OrionPurchaseFlowViewModel_Factory(j<OrionIntroScreenNavigationValidator> jVar) {
        this.introScreenNavigationValidatorProvider = jVar;
    }

    public static OrionPurchaseFlowViewModel_Factory create(j<OrionIntroScreenNavigationValidator> jVar) {
        return new OrionPurchaseFlowViewModel_Factory(jVar);
    }

    public static OrionPurchaseFlowViewModel newInstance(OrionIntroScreenNavigationValidator orionIntroScreenNavigationValidator) {
        return new OrionPurchaseFlowViewModel(orionIntroScreenNavigationValidator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPurchaseFlowViewModel m768get() {
        return newInstance((OrionIntroScreenNavigationValidator) this.introScreenNavigationValidatorProvider.get());
    }
}
