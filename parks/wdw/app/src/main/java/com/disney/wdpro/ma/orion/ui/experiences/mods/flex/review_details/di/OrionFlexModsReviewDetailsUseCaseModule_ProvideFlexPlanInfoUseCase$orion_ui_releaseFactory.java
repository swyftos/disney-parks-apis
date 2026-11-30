package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsReviewDetailsUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory implements e<OrionFetchFlexPlanInformationUseCase> {
    private final j<OrionFetchFlexPlanInformationUseCaseImpl> implProvider;
    private final OrionFlexModsReviewDetailsUseCaseModule module;

    private OrionFlexModsReviewDetailsUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, j<OrionFetchFlexPlanInformationUseCaseImpl> jVar) {
        this.module = orionFlexModsReviewDetailsUseCaseModule;
        this.implProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, j<OrionFetchFlexPlanInformationUseCaseImpl> jVar) {
        return new OrionFlexModsReviewDetailsUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory(orionFlexModsReviewDetailsUseCaseModule, jVar);
    }

    public static OrionFetchFlexPlanInformationUseCase provideFlexPlanInfoUseCase$orion_ui_release(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, OrionFetchFlexPlanInformationUseCaseImpl orionFetchFlexPlanInformationUseCaseImpl) {
        return (OrionFetchFlexPlanInformationUseCase) i.e(orionFlexModsReviewDetailsUseCaseModule.provideFlexPlanInfoUseCase$orion_ui_release(orionFetchFlexPlanInformationUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFetchFlexPlanInformationUseCase m390get() {
        return provideFlexPlanInfoUseCase$orion_ui_release(this.module, (OrionFetchFlexPlanInformationUseCaseImpl) this.implProvider.get());
    }
}
