package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ThawRecommendedOfferUseCase_Factory implements e<ThawRecommendedOfferUseCase> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowRepositoryProvider;
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private ThawRecommendedOfferUseCase_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2) {
        this.arrivalWindowRepositoryProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static ThawRecommendedOfferUseCase_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2) {
        return new ThawRecommendedOfferUseCase_Factory(jVar, jVar2);
    }

    public static ThawRecommendedOfferUseCase newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        return new ThawRecommendedOfferUseCase(mobileOrderArrivalWindowsRepository, mobileOrderArrivalWindowErrorRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ThawRecommendedOfferUseCase m20get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowRepositoryProvider.get(), (MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get());
    }
}
