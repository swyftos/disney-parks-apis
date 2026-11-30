package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceWaitTimeModule_ProvideWaitTimesUseCase$orion_ui_releaseFactory implements e<OrionRealTimeWaitTimesUseCase> {
    private final j<OrionWaitTimesUseCaseFacilityUiImpl> implProvider;
    private final OrionExperienceWaitTimeModule module;

    private OrionExperienceWaitTimeModule_ProvideWaitTimesUseCase$orion_ui_releaseFactory(OrionExperienceWaitTimeModule orionExperienceWaitTimeModule, j<OrionWaitTimesUseCaseFacilityUiImpl> jVar) {
        this.module = orionExperienceWaitTimeModule;
        this.implProvider = jVar;
    }

    public static OrionExperienceWaitTimeModule_ProvideWaitTimesUseCase$orion_ui_releaseFactory create(OrionExperienceWaitTimeModule orionExperienceWaitTimeModule, j<OrionWaitTimesUseCaseFacilityUiImpl> jVar) {
        return new OrionExperienceWaitTimeModule_ProvideWaitTimesUseCase$orion_ui_releaseFactory(orionExperienceWaitTimeModule, jVar);
    }

    public static OrionRealTimeWaitTimesUseCase provideWaitTimesUseCase$orion_ui_release(OrionExperienceWaitTimeModule orionExperienceWaitTimeModule, OrionWaitTimesUseCaseFacilityUiImpl orionWaitTimesUseCaseFacilityUiImpl) {
        return (OrionRealTimeWaitTimesUseCase) i.e(orionExperienceWaitTimeModule.provideWaitTimesUseCase$orion_ui_release(orionWaitTimesUseCaseFacilityUiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionRealTimeWaitTimesUseCase m412get() {
        return provideWaitTimesUseCase$orion_ui_release(this.module, (OrionWaitTimesUseCaseFacilityUiImpl) this.implProvider.get());
    }
}
