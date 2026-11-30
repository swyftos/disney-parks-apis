package com.disney.wdpro.apcommerce.ui.managers;

import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APUpgradesDataManagerImpl_Factory implements tk0.e<APUpgradesDataManagerImpl> {
    private final tk0.j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final tk0.j<APCommerceResourceProvider> apCommerceResourceProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<AvatarApiClient> avatarApiClientProvider;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<PassesResourceManager> passesResourceManagerProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<UserApiClient> userApiClientProvider;

    private APUpgradesDataManagerImpl_Factory(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<APCommerceResourceProvider> jVar3, tk0.j<AvatarApiClient> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<ProfileManager> jVar6, tk0.j<x> jVar7, tk0.j<UserApiClient> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.j> jVar10, tk0.j<PassesResourceManager> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12) {
        this.ticketsAndPassesTmsApiClientProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
        this.apCommerceResourceProvider = jVar3;
        this.avatarApiClientProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.profileManagerProvider = jVar6;
        this.timeProvider = jVar7;
        this.userApiClientProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.commonsEnvironmentProvider = jVar10;
        this.passesResourceManagerProvider = jVar11;
        this.appVersionUtilsProvider = jVar12;
    }

    public static APUpgradesDataManagerImpl_Factory create(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<APCommerceResourceProvider> jVar3, tk0.j<AvatarApiClient> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<ProfileManager> jVar6, tk0.j<x> jVar7, tk0.j<UserApiClient> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.j> jVar10, tk0.j<PassesResourceManager> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12) {
        return new APUpgradesDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static APUpgradesDataManagerImpl newInstance(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, AvatarApiClient avatarApiClient, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager, x xVar, UserApiClient userApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, PassesResourceManager passesResourceManager, com.disney.wdpro.commons.utils.a aVar) {
        return new APUpgradesDataManagerImpl(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, avatarApiClient, fVar, profileManager, xVar, userApiClient, remoteConfiguration, jVar, passesResourceManager, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APUpgradesDataManagerImpl m228get() {
        return newInstance((TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (APCommerceConfiguration) this.apCommerceConfigurationProvider.get(), (APCommerceResourceProvider) this.apCommerceResourceProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (PassesResourceManager) this.passesResourceManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
