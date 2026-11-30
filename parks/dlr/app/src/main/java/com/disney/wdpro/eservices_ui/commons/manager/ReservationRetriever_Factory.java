package com.disney.wdpro.eservices_ui.commons.manager;

import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ReservationManagerImpl;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReservationRetriever_Factory implements e<ReservationRetriever> {
    private final j<AccessManager> accessManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<ReservationManagerImpl> reservationManagerProvider;
    private final j<ResortConfiguration> resortDinePlansConfigurationProvider;

    private ReservationRetriever_Factory(j<ResortConfiguration> jVar, j<ReservationManagerImpl> jVar2, j<DateTimeUtils> jVar3, j<AccessManager> jVar4, j<ItineraryCacheApiClient> jVar5) {
        this.resortDinePlansConfigurationProvider = jVar;
        this.reservationManagerProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.accessManagerProvider = jVar4;
        this.itineraryCacheApiClientProvider = jVar5;
    }

    public static ReservationRetriever_Factory create(j<ResortConfiguration> jVar, j<ReservationManagerImpl> jVar2, j<DateTimeUtils> jVar3, j<AccessManager> jVar4, j<ItineraryCacheApiClient> jVar5) {
        return new ReservationRetriever_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ReservationRetriever newInstance(ResortConfiguration resortConfiguration, ReservationManagerImpl reservationManagerImpl, DateTimeUtils dateTimeUtils, AccessManager accessManager, ItineraryCacheApiClient itineraryCacheApiClient) {
        return new ReservationRetriever(resortConfiguration, reservationManagerImpl, dateTimeUtils, accessManager, itineraryCacheApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationRetriever m35get() {
        return newInstance((ResortConfiguration) this.resortDinePlansConfigurationProvider.get(), (ReservationManagerImpl) this.reservationManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get());
    }
}
