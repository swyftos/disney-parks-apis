package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsModifyExperienceUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory implements e<OrionFetchFlexPlanInformationUseCase> {
    private final j<OrionFetchFlexPlanInformationUseCaseImpl> implProvider;
    private final OrionFlexModsModifyExperienceUseCaseModule module;

    private OrionFlexModsModifyExperienceUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory(OrionFlexModsModifyExperienceUseCaseModule orionFlexModsModifyExperienceUseCaseModule, j<OrionFetchFlexPlanInformationUseCaseImpl> jVar) {
        this.module = orionFlexModsModifyExperienceUseCaseModule;
        this.implProvider = jVar;
    }

    public static OrionFlexModsModifyExperienceUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceUseCaseModule orionFlexModsModifyExperienceUseCaseModule, j<OrionFetchFlexPlanInformationUseCaseImpl> jVar) {
        return new OrionFlexModsModifyExperienceUseCaseModule_ProvideFlexPlanInfoUseCase$orion_ui_releaseFactory(orionFlexModsModifyExperienceUseCaseModule, jVar);
    }

    public static OrionFetchFlexPlanInformationUseCase provideFlexPlanInfoUseCase$orion_ui_release(OrionFlexModsModifyExperienceUseCaseModule orionFlexModsModifyExperienceUseCaseModule, OrionFetchFlexPlanInformationUseCaseImpl orionFetchFlexPlanInformationUseCaseImpl) {
        return (OrionFetchFlexPlanInformationUseCase) i.e(orionFlexModsModifyExperienceUseCaseModule.provideFlexPlanInfoUseCase$orion_ui_release(orionFetchFlexPlanInformationUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFetchFlexPlanInformationUseCase m330get() {
        return provideFlexPlanInfoUseCase$orion_ui_release(this.module, (OrionFetchFlexPlanInformationUseCaseImpl) this.implProvider.get());
    }
}
