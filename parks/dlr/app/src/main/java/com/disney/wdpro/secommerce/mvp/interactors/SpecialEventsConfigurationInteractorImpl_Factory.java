package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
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
public final class SpecialEventsConfigurationInteractorImpl_Factory implements tk0.e<SpecialEventsConfigurationInteractorImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;
    private final j<SpecialEventsApiClient> specialEventsApiClientProvider;
    private final j<x> timeProvider;

    private SpecialEventsConfigurationInteractorImpl_Factory(j<SpecialEventCommerceResourceProvider> jVar, j<SpecialEventCommerceConfiguration> jVar2, j<SpecialEventsApiClient> jVar3, j<com.disney.wdpro.httpclient.authentication.f> jVar4, j<x> jVar5, j<ProfileManager> jVar6, j<SpecialEventCommerceDataManager> jVar7, j<CommerceHybridConfiguration> jVar8, j<ItineraryApiClient> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<GlobalResourceManager> jVar12, j<CBCommerceSpecialEventsManager> jVar13) {
        this.specialEventCommerceResourceProvider = jVar;
        this.specialEventCommerceConfigurationProvider = jVar2;
        this.specialEventsApiClientProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
        this.profileManagerProvider = jVar6;
        this.specialEventCommerceDataManagerProvider = jVar7;
        this.commerceHybridConfigurationProvider = jVar8;
        this.itineraryApiClientProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.globalResourceManagerProvider = jVar12;
        this.cbCommerceSpecialEventsManagerProvider = jVar13;
    }

    public static SpecialEventsConfigurationInteractorImpl_Factory create(j<SpecialEventCommerceResourceProvider> jVar, j<SpecialEventCommerceConfiguration> jVar2, j<SpecialEventsApiClient> jVar3, j<com.disney.wdpro.httpclient.authentication.f> jVar4, j<x> jVar5, j<ProfileManager> jVar6, j<SpecialEventCommerceDataManager> jVar7, j<CommerceHybridConfiguration> jVar8, j<ItineraryApiClient> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<GlobalResourceManager> jVar12, j<CBCommerceSpecialEventsManager> jVar13) {
        return new SpecialEventsConfigurationInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static SpecialEventsConfigurationInteractorImpl newInstance(SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventsApiClient specialEventsApiClient, com.disney.wdpro.httpclient.authentication.f fVar, x xVar, ProfileManager profileManager, SpecialEventCommerceDataManager specialEventCommerceDataManager, CommerceHybridConfiguration commerceHybridConfiguration, ItineraryApiClient itineraryApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        return new SpecialEventsConfigurationInteractorImpl(specialEventCommerceResourceProvider, specialEventCommerceConfiguration, specialEventsApiClient, fVar, xVar, profileManager, specialEventCommerceDataManager, commerceHybridConfiguration, itineraryApiClient, remoteConfiguration, aVar, globalResourceManager, cBCommerceSpecialEventsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsConfigurationInteractorImpl m21get() {
        return newInstance((SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (SpecialEventsApiClient) this.specialEventsApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get(), (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get(), (ItineraryApiClient) this.itineraryApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
