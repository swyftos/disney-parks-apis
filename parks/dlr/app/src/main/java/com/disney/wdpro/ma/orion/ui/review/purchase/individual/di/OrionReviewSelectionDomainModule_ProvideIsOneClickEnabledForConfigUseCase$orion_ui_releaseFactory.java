package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory implements e<OrionIsOneClickEnabledForConfigUseCase> {
    private final j<a> appVersionUtilsProvider;
    private final OrionReviewSelectionDomainModule module;

    private OrionReviewSelectionDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<a> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.appVersionUtilsProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<a> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static OrionIsOneClickEnabledForConfigUseCase provideIsOneClickEnabledForConfigUseCase$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, a aVar) {
        return (OrionIsOneClickEnabledForConfigUseCase) i.e(orionReviewSelectionDomainModule.provideIsOneClickEnabledForConfigUseCase$orion_ui_release(aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIsOneClickEnabledForConfigUseCase m897get() {
        return provideIsOneClickEnabledForConfigUseCase$orion_ui_release(this.module, (a) this.appVersionUtilsProvider.get());
    }
}
