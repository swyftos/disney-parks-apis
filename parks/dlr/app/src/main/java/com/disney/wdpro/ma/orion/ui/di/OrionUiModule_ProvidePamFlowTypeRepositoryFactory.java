package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepositoryImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvidePamFlowTypeRepositoryFactory implements tk0.e<PamFlowTypeRepository> {
    private final tk0.j<PamFlowTypeRepositoryImpl> implProvider;
    private final OrionUiModule module;

    private OrionUiModule_ProvidePamFlowTypeRepositoryFactory(OrionUiModule orionUiModule, tk0.j<PamFlowTypeRepositoryImpl> jVar) {
        this.module = orionUiModule;
        this.implProvider = jVar;
    }

    public static OrionUiModule_ProvidePamFlowTypeRepositoryFactory create(OrionUiModule orionUiModule, tk0.j<PamFlowTypeRepositoryImpl> jVar) {
        return new OrionUiModule_ProvidePamFlowTypeRepositoryFactory(orionUiModule, jVar);
    }

    public static PamFlowTypeRepository providePamFlowTypeRepository(OrionUiModule orionUiModule, PamFlowTypeRepositoryImpl pamFlowTypeRepositoryImpl) {
        return (PamFlowTypeRepository) tk0.i.e(orionUiModule.providePamFlowTypeRepository(pamFlowTypeRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamFlowTypeRepository m217get() {
        return providePamFlowTypeRepository(this.module, (PamFlowTypeRepositoryImpl) this.implProvider.get());
    }
}
