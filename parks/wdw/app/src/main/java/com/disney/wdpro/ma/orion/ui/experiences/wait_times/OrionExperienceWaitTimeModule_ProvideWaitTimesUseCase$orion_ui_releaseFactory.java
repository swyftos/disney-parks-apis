package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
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
