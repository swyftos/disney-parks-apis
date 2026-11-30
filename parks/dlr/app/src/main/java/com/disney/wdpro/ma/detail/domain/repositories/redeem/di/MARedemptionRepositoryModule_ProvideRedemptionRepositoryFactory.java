package com.disney.wdpro.ma.detail.domain.repositories.redeem.di;

import com.disney.wdpro.ma.detail.domain.repositories.redeem.MARedemptionRepository;
import com.disney.wdpro.ma.detail.domain.repositories.redeem.MARedemptionRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MARedemptionRepositoryModule_ProvideRedemptionRepositoryFactory implements e<MARedemptionRepository> {
    private final MARedemptionRepositoryModule module;
    private final j<MARedemptionRepositoryImpl> redemptionRepositoryProvider;

    private MARedemptionRepositoryModule_ProvideRedemptionRepositoryFactory(MARedemptionRepositoryModule mARedemptionRepositoryModule, j<MARedemptionRepositoryImpl> jVar) {
        this.module = mARedemptionRepositoryModule;
        this.redemptionRepositoryProvider = jVar;
    }

    public static MARedemptionRepositoryModule_ProvideRedemptionRepositoryFactory create(MARedemptionRepositoryModule mARedemptionRepositoryModule, j<MARedemptionRepositoryImpl> jVar) {
        return new MARedemptionRepositoryModule_ProvideRedemptionRepositoryFactory(mARedemptionRepositoryModule, jVar);
    }

    public static MARedemptionRepository provideRedemptionRepository(MARedemptionRepositoryModule mARedemptionRepositoryModule, MARedemptionRepositoryImpl mARedemptionRepositoryImpl) {
        return (MARedemptionRepository) i.e(mARedemptionRepositoryModule.provideRedemptionRepository(mARedemptionRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedemptionRepository m29get() {
        return provideRedemptionRepository(this.module, (MARedemptionRepositoryImpl) this.redemptionRepositoryProvider.get());
    }
}
