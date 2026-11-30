package com.disney.wdpro.ma.orion.domain.repositories.entitlement.di;

import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepository;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEntitlementRepositoryModule_ProvideEntitlementRepositoryFactory implements e<OrionEntitlementRepository> {
    private final OrionEntitlementRepositoryModule module;
    private final j<OrionEntitlementRepositoryImpl> repositoryProvider;

    private OrionEntitlementRepositoryModule_ProvideEntitlementRepositoryFactory(OrionEntitlementRepositoryModule orionEntitlementRepositoryModule, j<OrionEntitlementRepositoryImpl> jVar) {
        this.module = orionEntitlementRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionEntitlementRepositoryModule_ProvideEntitlementRepositoryFactory create(OrionEntitlementRepositoryModule orionEntitlementRepositoryModule, j<OrionEntitlementRepositoryImpl> jVar) {
        return new OrionEntitlementRepositoryModule_ProvideEntitlementRepositoryFactory(orionEntitlementRepositoryModule, jVar);
    }

    public static OrionEntitlementRepository provideEntitlementRepository(OrionEntitlementRepositoryModule orionEntitlementRepositoryModule, OrionEntitlementRepositoryImpl orionEntitlementRepositoryImpl) {
        return (OrionEntitlementRepository) i.e(orionEntitlementRepositoryModule.provideEntitlementRepository(orionEntitlementRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEntitlementRepository m35get() {
        return provideEntitlementRepository(this.module, (OrionEntitlementRepositoryImpl) this.repositoryProvider.get());
    }
}
