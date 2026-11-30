package com.disney.wdpro.ma.orion.domain;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetCommonContentUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetContentUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionCommonScreenContentModule_ProvideOrionGeniePlusV2GetCommonContentUseCaseFactory implements e<OrionGeniePlusV2GetContentUseCase> {
    private final j<OrionGeniePlusV2GetCommonContentUseCaseImpl> implProvider;
    private final OrionCommonScreenContentModule module;

    private OrionCommonScreenContentModule_ProvideOrionGeniePlusV2GetCommonContentUseCaseFactory(OrionCommonScreenContentModule orionCommonScreenContentModule, j<OrionGeniePlusV2GetCommonContentUseCaseImpl> jVar) {
        this.module = orionCommonScreenContentModule;
        this.implProvider = jVar;
    }

    public static OrionCommonScreenContentModule_ProvideOrionGeniePlusV2GetCommonContentUseCaseFactory create(OrionCommonScreenContentModule orionCommonScreenContentModule, j<OrionGeniePlusV2GetCommonContentUseCaseImpl> jVar) {
        return new OrionCommonScreenContentModule_ProvideOrionGeniePlusV2GetCommonContentUseCaseFactory(orionCommonScreenContentModule, jVar);
    }

    public static OrionGeniePlusV2GetContentUseCase provideOrionGeniePlusV2GetCommonContentUseCase(OrionCommonScreenContentModule orionCommonScreenContentModule, OrionGeniePlusV2GetCommonContentUseCaseImpl orionGeniePlusV2GetCommonContentUseCaseImpl) {
        return (OrionGeniePlusV2GetContentUseCase) i.e(orionCommonScreenContentModule.provideOrionGeniePlusV2GetCommonContentUseCase(orionGeniePlusV2GetCommonContentUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2GetContentUseCase m1get() {
        return provideOrionGeniePlusV2GetCommonContentUseCase(this.module, (OrionGeniePlusV2GetCommonContentUseCaseImpl) this.implProvider.get());
    }
}
