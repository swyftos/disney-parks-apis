package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory implements e<OrionGeniePlusAvailabilityUseCase> {
    private final OrionGeniePlusV2IntroUseCaseModule module;
    private final j<OrionGeniePlusAvailabilityRepositoryImpl> repositoryProvider;

    private OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        this.module = orionGeniePlusV2IntroUseCaseModule;
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory create(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        return new OrionGeniePlusV2IntroUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory(orionGeniePlusV2IntroUseCaseModule, jVar);
    }

    public static OrionGeniePlusAvailabilityUseCase provideGeniePlusAvailabilityUseCase$orion_ui_release(OrionGeniePlusV2IntroUseCaseModule orionGeniePlusV2IntroUseCaseModule, OrionGeniePlusAvailabilityRepositoryImpl orionGeniePlusAvailabilityRepositoryImpl) {
        return (OrionGeniePlusAvailabilityUseCase) i.e(orionGeniePlusV2IntroUseCaseModule.provideGeniePlusAvailabilityUseCase$orion_ui_release(orionGeniePlusAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityUseCase m428get() {
        return provideGeniePlusAvailabilityUseCase$orion_ui_release(this.module, (OrionGeniePlusAvailabilityRepositoryImpl) this.repositoryProvider.get());
    }
}
