package com.disney.wdpro.apcommerce.ui.managers;

import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;

/* JADX INFO: loaded from: classes33.dex */
public final class APSalesDataManagerImpl_Factory implements jm0.e<APSalesDataManagerImpl> {
    private final jm0.j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final jm0.j<APCommerceResourceProvider> apCommerceResourceProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<AvatarApiClient> avatarApiClientProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<FriendApiClient> friendApiClientProvider;
    private final jm0.j<PassesResourceManager> passesResourceManagerProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final jm0.j<x> timeProvider;

    private APSalesDataManagerImpl_Factory(jm0.j<TicketsAndPassesTmsApiClient> jVar, jm0.j<APCommerceConfiguration> jVar2, jm0.j<APCommerceResourceProvider> jVar3, jm0.j<FriendApiClient> jVar4, jm0.j<AvatarApiClient> jVar5, jm0.j<ProfileManager> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<x> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.j> jVar10, jm0.j<PassesResourceManager> jVar11) {
        this.ticketsAndPassesTmsApiClientProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
        this.apCommerceResourceProvider = jVar3;
        this.friendApiClientProvider = jVar4;
        this.avatarApiClientProvider = jVar5;
        this.profileManagerProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.timeProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.commonsEnvironmentProvider = jVar10;
        this.passesResourceManagerProvider = jVar11;
    }

    public static APSalesDataManagerImpl_Factory create(jm0.j<TicketsAndPassesTmsApiClient> jVar, jm0.j<APCommerceConfiguration> jVar2, jm0.j<APCommerceResourceProvider> jVar3, jm0.j<FriendApiClient> jVar4, jm0.j<AvatarApiClient> jVar5, jm0.j<ProfileManager> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<x> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.j> jVar10, jm0.j<PassesResourceManager> jVar11) {
        return new APSalesDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static APSalesDataManagerImpl newInstance(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, FriendApiClient friendApiClient, AvatarApiClient avatarApiClient, ProfileManager profileManager, AuthenticationManager authenticationManager, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, PassesResourceManager passesResourceManager) {
        return new APSalesDataManagerImpl(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, friendApiClient, avatarApiClient, profileManager, authenticationManager, xVar, remoteConfiguration, jVar, passesResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APSalesDataManagerImpl m103get() {
        return newInstance((TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (APCommerceConfiguration) this.apCommerceConfigurationProvider.get(), (APCommerceResourceProvider) this.apCommerceResourceProvider.get(), (FriendApiClient) this.friendApiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (PassesResourceManager) this.passesResourceManagerProvider.get());
    }
}
