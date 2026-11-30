package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory implements e<OrionGeniePlusAvailabilityUseCase> {
    private final OrionGeniePlusParkSelectUseCaseModule module;
    private final j<OrionGeniePlusAvailabilityRepositoryImpl> repositoryImplProvider;

    private OrionGeniePlusParkSelectUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory(OrionGeniePlusParkSelectUseCaseModule orionGeniePlusParkSelectUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        this.module = orionGeniePlusParkSelectUseCaseModule;
        this.repositoryImplProvider = jVar;
    }

    public static OrionGeniePlusParkSelectUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory create(OrionGeniePlusParkSelectUseCaseModule orionGeniePlusParkSelectUseCaseModule, j<OrionGeniePlusAvailabilityRepositoryImpl> jVar) {
        return new OrionGeniePlusParkSelectUseCaseModule_ProvideGeniePlusAvailabilityUseCase$orion_ui_releaseFactory(orionGeniePlusParkSelectUseCaseModule, jVar);
    }

    public static OrionGeniePlusAvailabilityUseCase provideGeniePlusAvailabilityUseCase$orion_ui_release(OrionGeniePlusParkSelectUseCaseModule orionGeniePlusParkSelectUseCaseModule, OrionGeniePlusAvailabilityRepositoryImpl orionGeniePlusAvailabilityRepositoryImpl) {
        return (OrionGeniePlusAvailabilityUseCase) i.e(orionGeniePlusParkSelectUseCaseModule.provideGeniePlusAvailabilityUseCase$orion_ui_release(orionGeniePlusAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityUseCase m766get() {
        return provideGeniePlusAvailabilityUseCase$orion_ui_release(this.module, (OrionGeniePlusAvailabilityRepositoryImpl) this.repositoryImplProvider.get());
    }
}
