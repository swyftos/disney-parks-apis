package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetOneClickEligibilityUseCase> {
    private final OrionReviewSelectionDomainModule module;

    private OrionReviewSelectionDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule) {
        this.module = orionReviewSelectionDomainModule;
    }

    public static OrionReviewSelectionDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule) {
        return new OrionReviewSelectionDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory(orionReviewSelectionDomainModule);
    }

    public static OrionPaymentGetOneClickEligibilityUseCase provideOneClickEligibilityUseCase$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule) {
        return (OrionPaymentGetOneClickEligibilityUseCase) i.e(orionReviewSelectionDomainModule.provideOneClickEligibilityUseCase$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetOneClickEligibilityUseCase m898get() {
        return provideOneClickEligibilityUseCase$orion_ui_release(this.module);
    }
}
