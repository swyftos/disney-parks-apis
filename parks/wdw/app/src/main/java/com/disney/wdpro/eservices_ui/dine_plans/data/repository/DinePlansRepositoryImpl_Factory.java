package com.disney.wdpro.eservices_ui.dine_plans.data.repository;

import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClient;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class DinePlansRepositoryImpl_Factory implements e<DinePlansRepositoryImpl> {
    private final j<DiningAnalyticsUtils> analyticsUtilsProvider;
    private final j<DinePlansApiClient> dinePlansApiClientProvider;
    private final j<Executor> executorProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;

    private DinePlansRepositoryImpl_Factory(j<ReservationRetriever> jVar, j<DinePlansApiClient> jVar2, j<DiningAnalyticsUtils> jVar3, j<Executor> jVar4) {
        this.reservationRetrieverProvider = jVar;
        this.dinePlansApiClientProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.executorProvider = jVar4;
    }

    public static DinePlansRepositoryImpl_Factory create(j<ReservationRetriever> jVar, j<DinePlansApiClient> jVar2, j<DiningAnalyticsUtils> jVar3, j<Executor> jVar4) {
        return new DinePlansRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DinePlansRepositoryImpl newInstance(ReservationRetriever reservationRetriever, DinePlansApiClient dinePlansApiClient, DiningAnalyticsUtils diningAnalyticsUtils, Executor executor) {
        return new DinePlansRepositoryImpl(reservationRetriever, dinePlansApiClient, diningAnalyticsUtils, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansRepositoryImpl m3get() {
        return newInstance((ReservationRetriever) this.reservationRetrieverProvider.get(), (DinePlansApiClient) this.dinePlansApiClientProvider.get(), (DiningAnalyticsUtils) this.analyticsUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
