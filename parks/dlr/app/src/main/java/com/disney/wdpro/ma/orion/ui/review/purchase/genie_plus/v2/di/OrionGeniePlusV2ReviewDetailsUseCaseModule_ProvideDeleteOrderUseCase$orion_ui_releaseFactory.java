package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailsUseCaseModule_ProvideDeleteOrderUseCase$orion_ui_releaseFactory implements e<OrionGeniePlusV2DeleteOrderUseCase> {
    private final j<OrionGeniePlusOrderRepositoryImpl> implProvider;
    private final OrionGeniePlusV2ReviewDetailsUseCaseModule module;

    private OrionGeniePlusV2ReviewDetailsUseCaseModule_ProvideDeleteOrderUseCase$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailsUseCaseModule orionGeniePlusV2ReviewDetailsUseCaseModule, j<OrionGeniePlusOrderRepositoryImpl> jVar) {
        this.module = orionGeniePlusV2ReviewDetailsUseCaseModule;
        this.implProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailsUseCaseModule_ProvideDeleteOrderUseCase$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailsUseCaseModule orionGeniePlusV2ReviewDetailsUseCaseModule, j<OrionGeniePlusOrderRepositoryImpl> jVar) {
        return new OrionGeniePlusV2ReviewDetailsUseCaseModule_ProvideDeleteOrderUseCase$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailsUseCaseModule, jVar);
    }

    public static OrionGeniePlusV2DeleteOrderUseCase provideDeleteOrderUseCase$orion_ui_release(OrionGeniePlusV2ReviewDetailsUseCaseModule orionGeniePlusV2ReviewDetailsUseCaseModule, OrionGeniePlusOrderRepositoryImpl orionGeniePlusOrderRepositoryImpl) {
        return (OrionGeniePlusV2DeleteOrderUseCase) i.e(orionGeniePlusV2ReviewDetailsUseCaseModule.provideDeleteOrderUseCase$orion_ui_release(orionGeniePlusOrderRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2DeleteOrderUseCase m872get() {
        return provideDeleteOrderUseCase$orion_ui_release(this.module, (OrionGeniePlusOrderRepositoryImpl) this.implProvider.get());
    }
}
