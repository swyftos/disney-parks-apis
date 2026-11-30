package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsBaseInteractor_Factory implements tk0.e<SpecialEventsBaseInteractor> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;
    private final j<SpecialEventsApiClient> specialEventsApiClientProvider;
    private final j<x> timeProvider;

    private SpecialEventsBaseInteractor_Factory(j<SpecialEventCommerceResourceProvider> jVar, j<SpecialEventsApiClient> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<ProfileManager> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<x> jVar6, j<SpecialEventCommerceDataManager> jVar7, j<ItineraryApiClient> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<GlobalResourceManager> jVar11, j<CBCommerceSpecialEventsManager> jVar12) {
        this.specialEventCommerceResourceProvider = jVar;
        this.specialEventsApiClientProvider = jVar2;
        this.specialEventCommerceConfigurationProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.timeProvider = jVar6;
        this.specialEventCommerceDataManagerProvider = jVar7;
        this.itineraryApiClientProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.globalResourceManagerProvider = jVar11;
        this.cbCommerceSpecialEventsManagerProvider = jVar12;
    }

    public static SpecialEventsBaseInteractor_Factory create(j<SpecialEventCommerceResourceProvider> jVar, j<SpecialEventsApiClient> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<ProfileManager> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<x> jVar6, j<SpecialEventCommerceDataManager> jVar7, j<ItineraryApiClient> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<GlobalResourceManager> jVar11, j<CBCommerceSpecialEventsManager> jVar12) {
        return new SpecialEventsBaseInteractor_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static SpecialEventsBaseInteractor newInstance(SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventsApiClient specialEventsApiClient, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, x xVar, SpecialEventCommerceDataManager specialEventCommerceDataManager, ItineraryApiClient itineraryApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        return new SpecialEventsBaseInteractor(specialEventCommerceResourceProvider, specialEventsApiClient, specialEventCommerceConfiguration, profileManager, fVar, xVar, specialEventCommerceDataManager, itineraryApiClient, remoteConfiguration, aVar, globalResourceManager, cBCommerceSpecialEventsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsBaseInteractor m20get() {
        return newInstance((SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (SpecialEventsApiClient) this.specialEventsApiClientProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
