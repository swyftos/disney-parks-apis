package com.disney.wdpro.ma.das.domain.repositories.active.di;

import com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepository;
import com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasActiveEntitlementsRepositoryModule_ProvideDasActiveEntitlementsRepositoryFactory implements e<DasActiveEntitlementsRepository> {
    private final j<DasActiveEntitlementsRepositoryImpl> dasActiveEntitlementsRepositoryImplProvider;
    private final DasActiveEntitlementsRepositoryModule module;

    private DasActiveEntitlementsRepositoryModule_ProvideDasActiveEntitlementsRepositoryFactory(DasActiveEntitlementsRepositoryModule dasActiveEntitlementsRepositoryModule, j<DasActiveEntitlementsRepositoryImpl> jVar) {
        this.module = dasActiveEntitlementsRepositoryModule;
        this.dasActiveEntitlementsRepositoryImplProvider = jVar;
    }

    public static DasActiveEntitlementsRepositoryModule_ProvideDasActiveEntitlementsRepositoryFactory create(DasActiveEntitlementsRepositoryModule dasActiveEntitlementsRepositoryModule, j<DasActiveEntitlementsRepositoryImpl> jVar) {
        return new DasActiveEntitlementsRepositoryModule_ProvideDasActiveEntitlementsRepositoryFactory(dasActiveEntitlementsRepositoryModule, jVar);
    }

    public static DasActiveEntitlementsRepository provideDasActiveEntitlementsRepository(DasActiveEntitlementsRepositoryModule dasActiveEntitlementsRepositoryModule, DasActiveEntitlementsRepositoryImpl dasActiveEntitlementsRepositoryImpl) {
        return (DasActiveEntitlementsRepository) i.e(dasActiveEntitlementsRepositoryModule.provideDasActiveEntitlementsRepository(dasActiveEntitlementsRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasActiveEntitlementsRepository m251get() {
        return provideDasActiveEntitlementsRepository(this.module, (DasActiveEntitlementsRepositoryImpl) this.dasActiveEntitlementsRepositoryImplProvider.get());
    }
}
