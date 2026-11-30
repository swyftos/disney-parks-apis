package com.disney.wdpro.dine.service.manager.searchcalendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchCalendarDaysAndResort_Factory implements e<DineSearchCalendarDaysAndResort> {
    private final j<a> appVersionUtilsProvider;
    private final j<f> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<DineSearchCalendarDaysAndResort.SearchConfig> configProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<x> timeProvider;

    private DineSearchCalendarDaysAndResort_Factory(j<ItineraryApiClient> jVar, j<y> jVar2, j<com.disney.wdpro.commons.j> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5, j<x> jVar6, j<DineSearchCalendarDaysAndResort.SearchConfig> jVar7, j<DestinationCode> jVar8, j<f> jVar9) {
        this.itineraryApiClientProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
        this.commonsEnvironmentProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
        this.timeProvider = jVar6;
        this.configProvider = jVar7;
        this.destinationCodeProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
    }

    public static DineSearchCalendarDaysAndResort_Factory create(j<ItineraryApiClient> jVar, j<y> jVar2, j<com.disney.wdpro.commons.j> jVar3, j<RemoteConfiguration> jVar4, j<a> jVar5, j<x> jVar6, j<DineSearchCalendarDaysAndResort.SearchConfig> jVar7, j<DestinationCode> jVar8, j<f> jVar9) {
        return new DineSearchCalendarDaysAndResort_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static DineSearchCalendarDaysAndResort newInstance(ItineraryApiClient itineraryApiClient, y yVar, com.disney.wdpro.commons.j jVar, RemoteConfiguration remoteConfiguration, a aVar, x xVar, DineSearchCalendarDaysAndResort.SearchConfig searchConfig, DestinationCode destinationCode, f fVar) {
        return new DineSearchCalendarDaysAndResort(itineraryApiClient, yVar, jVar, remoteConfiguration, aVar, xVar, searchConfig, destinationCode, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineSearchCalendarDaysAndResort m475get() {
        return newInstance((ItineraryApiClient) this.itineraryApiClientProvider.get(), (y) this.oAuthApiClientProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (x) this.timeProvider.get(), (DineSearchCalendarDaysAndResort.SearchConfig) this.configProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
