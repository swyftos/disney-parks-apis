package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class AnalyticsDataUseCaseImpl_Factory implements e<AnalyticsDataUseCaseImpl> {
    private final j<MobileOrderCartRepository> repositoryProvider;

    private AnalyticsDataUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static AnalyticsDataUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar) {
        return new AnalyticsDataUseCaseImpl_Factory(jVar);
    }

    public static AnalyticsDataUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository) {
        return new AnalyticsDataUseCaseImpl(mobileOrderCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataUseCaseImpl m40get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get());
    }
}
