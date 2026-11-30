package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowErrorModule_ProvideRecommendArrivalWindowRepositoryFactory implements e<MobileOrderArrivalWindowErrorRepository> {
    private final MobileOrderArrivalWindowErrorModule module;

    private MobileOrderArrivalWindowErrorModule_ProvideRecommendArrivalWindowRepositoryFactory(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule) {
        this.module = mobileOrderArrivalWindowErrorModule;
    }

    public static MobileOrderArrivalWindowErrorModule_ProvideRecommendArrivalWindowRepositoryFactory create(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule) {
        return new MobileOrderArrivalWindowErrorModule_ProvideRecommendArrivalWindowRepositoryFactory(mobileOrderArrivalWindowErrorModule);
    }

    public static MobileOrderArrivalWindowErrorRepository provideRecommendArrivalWindowRepository(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule) {
        return (MobileOrderArrivalWindowErrorRepository) i.e(mobileOrderArrivalWindowErrorModule.provideRecommendArrivalWindowRepository());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderArrivalWindowErrorRepository m13get() {
        return provideRecommendArrivalWindowRepository(this.module);
    }
}
