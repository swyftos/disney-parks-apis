package com.disney.wdpro.eservices_ui.folio.data.repository;

import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClient;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioRepositoryImpl_Factory implements e<FolioRepositoryImpl> {
    private final j<FolioAnalyticsUtils> analyticsUtilsProvider;
    private final j<Executor> executorProvider;
    private final j<FolioApiClient> folioApiClientProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;

    private FolioRepositoryImpl_Factory(j<ReservationRetriever> jVar, j<FolioApiClient> jVar2, j<FolioAnalyticsUtils> jVar3, j<Executor> jVar4) {
        this.reservationRetrieverProvider = jVar;
        this.folioApiClientProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.executorProvider = jVar4;
    }

    public static FolioRepositoryImpl_Factory create(j<ReservationRetriever> jVar, j<FolioApiClient> jVar2, j<FolioAnalyticsUtils> jVar3, j<Executor> jVar4) {
        return new FolioRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FolioRepositoryImpl newInstance(ReservationRetriever reservationRetriever, FolioApiClient folioApiClient, FolioAnalyticsUtils folioAnalyticsUtils, Executor executor) {
        return new FolioRepositoryImpl(reservationRetriever, folioApiClient, folioAnalyticsUtils, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioRepositoryImpl m31get() {
        return newInstance((ReservationRetriever) this.reservationRetrieverProvider.get(), (FolioApiClient) this.folioApiClientProvider.get(), (FolioAnalyticsUtils) this.analyticsUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
