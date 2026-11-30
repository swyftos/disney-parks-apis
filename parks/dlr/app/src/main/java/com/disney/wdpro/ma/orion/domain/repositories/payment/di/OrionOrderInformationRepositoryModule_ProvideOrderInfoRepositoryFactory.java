package com.disney.wdpro.ma.orion.domain.repositories.payment.di;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOrderInformationRepositoryModule_ProvideOrderInfoRepositoryFactory implements e<OrionOrderInformationRepository> {
    private final OrionOrderInformationRepositoryModule module;
    private final j<OrionOrderInformationRepositoryImpl> orionOrderInformationRepositoryImplProvider;

    private OrionOrderInformationRepositoryModule_ProvideOrderInfoRepositoryFactory(OrionOrderInformationRepositoryModule orionOrderInformationRepositoryModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        this.module = orionOrderInformationRepositoryModule;
        this.orionOrderInformationRepositoryImplProvider = jVar;
    }

    public static OrionOrderInformationRepositoryModule_ProvideOrderInfoRepositoryFactory create(OrionOrderInformationRepositoryModule orionOrderInformationRepositoryModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        return new OrionOrderInformationRepositoryModule_ProvideOrderInfoRepositoryFactory(orionOrderInformationRepositoryModule, jVar);
    }

    public static OrionOrderInformationRepository provideOrderInfoRepository(OrionOrderInformationRepositoryModule orionOrderInformationRepositoryModule, OrionOrderInformationRepositoryImpl orionOrderInformationRepositoryImpl) {
        return (OrionOrderInformationRepository) i.e(orionOrderInformationRepositoryModule.provideOrderInfoRepository(orionOrderInformationRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationRepository m76get() {
        return provideOrderInfoRepository(this.module, (OrionOrderInformationRepositoryImpl) this.orionOrderInformationRepositoryImplProvider.get());
    }
}
