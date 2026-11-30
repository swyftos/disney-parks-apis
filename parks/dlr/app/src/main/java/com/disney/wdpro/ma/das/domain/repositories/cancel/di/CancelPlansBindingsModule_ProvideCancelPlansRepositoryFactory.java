package com.disney.wdpro.ma.das.domain.repositories.cancel.di;

import com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class CancelPlansBindingsModule_ProvideCancelPlansRepositoryFactory implements e<CancelPlansRepository> {
    private final CancelPlansBindingsModule module;
    private final j<CancelPlansRepositoryImpl> repositoryImplProvider;

    private CancelPlansBindingsModule_ProvideCancelPlansRepositoryFactory(CancelPlansBindingsModule cancelPlansBindingsModule, j<CancelPlansRepositoryImpl> jVar) {
        this.module = cancelPlansBindingsModule;
        this.repositoryImplProvider = jVar;
    }

    public static CancelPlansBindingsModule_ProvideCancelPlansRepositoryFactory create(CancelPlansBindingsModule cancelPlansBindingsModule, j<CancelPlansRepositoryImpl> jVar) {
        return new CancelPlansBindingsModule_ProvideCancelPlansRepositoryFactory(cancelPlansBindingsModule, jVar);
    }

    public static CancelPlansRepository provideCancelPlansRepository(CancelPlansBindingsModule cancelPlansBindingsModule, CancelPlansRepositoryImpl cancelPlansRepositoryImpl) {
        return (CancelPlansRepository) i.e(cancelPlansBindingsModule.provideCancelPlansRepository(cancelPlansRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelPlansRepository m261get() {
        return provideCancelPlansRepository(this.module, (CancelPlansRepositoryImpl) this.repositoryImplProvider.get());
    }
}
