package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideOrderInfoRepositoryFactory implements e<OrionOrderInformationRepository> {
    private final OrionReviewSelectionDomainModule module;
    private final j<OrionOrderInformationRepositoryImpl> orionOrderInformationRepositoryImplProvider;

    private OrionReviewSelectionDomainModule_ProvideOrderInfoRepositoryFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.orionOrderInformationRepositoryImplProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideOrderInfoRepositoryFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionOrderInformationRepositoryImpl> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideOrderInfoRepositoryFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static OrionOrderInformationRepository provideOrderInfoRepository(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, OrionOrderInformationRepositoryImpl orionOrderInformationRepositoryImpl) {
        return (OrionOrderInformationRepository) i.e(orionReviewSelectionDomainModule.provideOrderInfoRepository(orionOrderInformationRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationRepository m899get() {
        return provideOrderInfoRepository(this.module, (OrionOrderInformationRepositoryImpl) this.orionOrderInformationRepositoryImplProvider.get());
    }
}
