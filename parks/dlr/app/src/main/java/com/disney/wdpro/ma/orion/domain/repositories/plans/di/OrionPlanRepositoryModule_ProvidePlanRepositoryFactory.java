package com.disney.wdpro.ma.orion.domain.repositories.plans.di;

import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPlanRepositoryModule_ProvidePlanRepositoryFactory implements e<OrionPlanRepository> {
    private final j<OrionPlanRepositoryImpl> implProvider;
    private final OrionPlanRepositoryModule module;

    private OrionPlanRepositoryModule_ProvidePlanRepositoryFactory(OrionPlanRepositoryModule orionPlanRepositoryModule, j<OrionPlanRepositoryImpl> jVar) {
        this.module = orionPlanRepositoryModule;
        this.implProvider = jVar;
    }

    public static OrionPlanRepositoryModule_ProvidePlanRepositoryFactory create(OrionPlanRepositoryModule orionPlanRepositoryModule, j<OrionPlanRepositoryImpl> jVar) {
        return new OrionPlanRepositoryModule_ProvidePlanRepositoryFactory(orionPlanRepositoryModule, jVar);
    }

    public static OrionPlanRepository providePlanRepository(OrionPlanRepositoryModule orionPlanRepositoryModule, OrionPlanRepositoryImpl orionPlanRepositoryImpl) {
        return (OrionPlanRepository) i.e(orionPlanRepositoryModule.providePlanRepository(orionPlanRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPlanRepository m90get() {
        return providePlanRepository(this.module, (OrionPlanRepositoryImpl) this.implProvider.get());
    }
}
