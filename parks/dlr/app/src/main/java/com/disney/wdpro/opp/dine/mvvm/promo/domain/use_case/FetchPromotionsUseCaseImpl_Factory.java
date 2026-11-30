package com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FetchPromotionsUseCaseImpl_Factory implements e<FetchPromotionsUseCaseImpl> {
    private final j<MobileOrderPromotionsRepository> mobileOrderPromotionsRepositoryProvider;

    private FetchPromotionsUseCaseImpl_Factory(j<MobileOrderPromotionsRepository> jVar) {
        this.mobileOrderPromotionsRepositoryProvider = jVar;
    }

    public static FetchPromotionsUseCaseImpl_Factory create(j<MobileOrderPromotionsRepository> jVar) {
        return new FetchPromotionsUseCaseImpl_Factory(jVar);
    }

    public static FetchPromotionsUseCaseImpl newInstance(MobileOrderPromotionsRepository mobileOrderPromotionsRepository) {
        return new FetchPromotionsUseCaseImpl(mobileOrderPromotionsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchPromotionsUseCaseImpl m289get() {
        return newInstance((MobileOrderPromotionsRepository) this.mobileOrderPromotionsRepositoryProvider.get());
    }
}
