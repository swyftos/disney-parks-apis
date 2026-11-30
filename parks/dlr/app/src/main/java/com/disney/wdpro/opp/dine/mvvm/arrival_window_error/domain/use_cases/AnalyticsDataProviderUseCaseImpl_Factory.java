package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class AnalyticsDataProviderUseCaseImpl_Factory implements e<AnalyticsDataProviderUseCaseImpl> {
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private AnalyticsDataProviderUseCaseImpl_Factory(j<MobileOrderArrivalWindowErrorRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static AnalyticsDataProviderUseCaseImpl_Factory create(j<MobileOrderArrivalWindowErrorRepository> jVar) {
        return new AnalyticsDataProviderUseCaseImpl_Factory(jVar);
    }

    public static AnalyticsDataProviderUseCaseImpl newInstance(MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        return new AnalyticsDataProviderUseCaseImpl(mobileOrderArrivalWindowErrorRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataProviderUseCaseImpl m15get() {
        return newInstance((MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get());
    }
}
