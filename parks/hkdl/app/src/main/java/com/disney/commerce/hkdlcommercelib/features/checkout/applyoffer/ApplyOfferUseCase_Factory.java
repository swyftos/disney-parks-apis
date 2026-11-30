package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ApplyOfferUseCase_Factory implements e<ApplyOfferUseCase> {
    private final j<TranslationUseCase> translationUseCaseProvider;

    private ApplyOfferUseCase_Factory(j<TranslationUseCase> jVar) {
        this.translationUseCaseProvider = jVar;
    }

    public static ApplyOfferUseCase_Factory create(j<TranslationUseCase> jVar) {
        return new ApplyOfferUseCase_Factory(jVar);
    }

    public static ApplyOfferUseCase newInstance(TranslationUseCase translationUseCase) {
        return new ApplyOfferUseCase(translationUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApplyOfferUseCase m162get() {
        return newInstance((TranslationUseCase) this.translationUseCaseProvider.get());
    }
}
