package com.disney.wdpro.opp.dine.mvvm.promo.di;

import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepository;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsModule_ProvidePromotionsRepositoryFactory implements e<MobileOrderPromotionsRepository> {
    private final j<MobileOrderPromotionsRepositoryImpl> implProvider;
    private final MobileOrderPromotionsModule module;

    private MobileOrderPromotionsModule_ProvidePromotionsRepositoryFactory(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<MobileOrderPromotionsRepositoryImpl> jVar) {
        this.module = mobileOrderPromotionsModule;
        this.implProvider = jVar;
    }

    public static MobileOrderPromotionsModule_ProvidePromotionsRepositoryFactory create(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<MobileOrderPromotionsRepositoryImpl> jVar) {
        return new MobileOrderPromotionsModule_ProvidePromotionsRepositoryFactory(mobileOrderPromotionsModule, jVar);
    }

    public static MobileOrderPromotionsRepository providePromotionsRepository(MobileOrderPromotionsModule mobileOrderPromotionsModule, MobileOrderPromotionsRepositoryImpl mobileOrderPromotionsRepositoryImpl) {
        return (MobileOrderPromotionsRepository) i.e(mobileOrderPromotionsModule.providePromotionsRepository(mobileOrderPromotionsRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPromotionsRepository m286get() {
        return providePromotionsRepository(this.module, (MobileOrderPromotionsRepositoryImpl) this.implProvider.get());
    }
}
