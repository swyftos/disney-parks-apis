package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailableDatesUseCase$orion_ui_releaseFactory implements e<OrionGeniePlusAvailableDatesUseCase> {
    private final OrionGeniePlusV2IntroUseCaseModule module;
    private final j<OrionGeniePlusAvailabilityRepositoryImpl> repositoryProvider;

    private OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailableDatesUseCase$orion_ui_releaseFactory(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        this.module = orionGeniePlusV2IntroUseCaseModule;
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailableDatesUseCase$orion_ui_releaseFactory create(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        return new OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailableDatesUseCase$orion_ui_releaseFactory(orionGeniePlusV2IntroUseCaseModule, jVar);
    }

    public static OrionGeniePlusAvailableDatesUseCase provideGeniePlusAvailableDatesUseCase$orion_ui_release(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, OrionGeniePlusAvailabilityRepositoryImpl orionGeniePlusAvailabilityRepositoryImpl) {
        return (OrionGeniePlusAvailableDatesUseCase) i.e(orionGeniePlusV2IntroUseCaseModule.provideGeniePlusAvailableDatesUseCase$orion_ui_release(orionGeniePlusAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailableDatesUseCase m429get() {
        return provideGeniePlusAvailableDatesUseCase$orion_ui_release(this.module, (OrionGeniePlusAvailabilityRepositoryImpl) this.repositoryProvider.get());
    }
}
