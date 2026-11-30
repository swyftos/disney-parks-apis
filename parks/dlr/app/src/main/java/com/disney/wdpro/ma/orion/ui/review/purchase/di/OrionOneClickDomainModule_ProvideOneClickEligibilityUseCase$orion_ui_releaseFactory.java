package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetOneClickEligibilityUseCase> {
    private final OrionOneClickDomainModule module;

    private OrionOneClickDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory(OrionOneClickDomainModule orionOneClickDomainModule) {
        this.module = orionOneClickDomainModule;
    }

    public static OrionOneClickDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory create(OrionOneClickDomainModule orionOneClickDomainModule) {
        return new OrionOneClickDomainModule_ProvideOneClickEligibilityUseCase$orion_ui_releaseFactory(orionOneClickDomainModule);
    }

    public static OrionPaymentGetOneClickEligibilityUseCase provideOneClickEligibilityUseCase$orion_ui_release(OrionOneClickDomainModule orionOneClickDomainModule) {
        return (OrionPaymentGetOneClickEligibilityUseCase) i.e(orionOneClickDomainModule.provideOneClickEligibilityUseCase$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetOneClickEligibilityUseCase m847get() {
        return provideOneClickEligibilityUseCase$orion_ui_release(this.module);
    }
}
