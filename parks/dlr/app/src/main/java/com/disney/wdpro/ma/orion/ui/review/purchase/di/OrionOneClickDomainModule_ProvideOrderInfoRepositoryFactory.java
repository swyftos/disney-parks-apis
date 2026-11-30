package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickDomainModule_ProvideOrderInfoRepositoryFactory implements e<OrionOrderInformationRepository> {
    private final OrionOneClickDomainModule module;
    private final j<OrionOrderInformationRepositoryImpl> orionOrderInformationRepositoryImplProvider;

    private OrionOneClickDomainModule_ProvideOrderInfoRepositoryFactory(OrionOneClickDomainModule orionOneClickDomainModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        this.module = orionOneClickDomainModule;
        this.orionOrderInformationRepositoryImplProvider = jVar;
    }

    public static OrionOneClickDomainModule_ProvideOrderInfoRepositoryFactory create(OrionOneClickDomainModule orionOneClickDomainModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        return new OrionOneClickDomainModule_ProvideOrderInfoRepositoryFactory(orionOneClickDomainModule, jVar);
    }

    public static OrionOrderInformationRepository provideOrderInfoRepository(OrionOneClickDomainModule orionOneClickDomainModule, OrionOrderInformationRepositoryImpl orionOrderInformationRepositoryImpl) {
        return (OrionOrderInformationRepository) i.e(orionOneClickDomainModule.provideOrderInfoRepository(orionOrderInformationRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationRepository m848get() {
        return provideOrderInfoRepository(this.module, (OrionOrderInformationRepositoryImpl) this.orionOrderInformationRepositoryImplProvider.get());
    }
}
