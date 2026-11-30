package com.disney.wdpro.apcommerce.ui.managers;

import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APSalesDataManagerImpl_Factory implements tk0.e<APSalesDataManagerImpl> {
    private final tk0.j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final tk0.j<APCommerceResourceProvider> apCommerceResourceProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<AvatarApiClient> avatarApiClientProvider;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<FriendApiClient> friendApiClientProvider;
    private final tk0.j<PassesResourceManager> passesResourceManagerProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final tk0.j<x> timeProvider;

    private APSalesDataManagerImpl_Factory(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<APCommerceResourceProvider> jVar3, tk0.j<FriendApiClient> jVar4, tk0.j<AvatarApiClient> jVar5, tk0.j<ProfileManager> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<x> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.j> jVar10, tk0.j<PassesResourceManager> jVar11) {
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

    public static APSalesDataManagerImpl_Factory create(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<APCommerceResourceProvider> jVar3, tk0.j<FriendApiClient> jVar4, tk0.j<AvatarApiClient> jVar5, tk0.j<ProfileManager> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<x> jVar8, tk0.j<RemoteConfiguration> jVar9, tk0.j<com.disney.wdpro.commons.j> jVar10, tk0.j<PassesResourceManager> jVar11) {
        return new APSalesDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static APSalesDataManagerImpl newInstance(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, FriendApiClient friendApiClient, AvatarApiClient avatarApiClient, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, PassesResourceManager passesResourceManager) {
        return new APSalesDataManagerImpl(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, friendApiClient, avatarApiClient, profileManager, fVar, xVar, remoteConfiguration, jVar, passesResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APSalesDataManagerImpl m227get() {
        return newInstance((TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (APCommerceConfiguration) this.apCommerceConfigurationProvider.get(), (APCommerceResourceProvider) this.apCommerceResourceProvider.get(), (FriendApiClient) this.friendApiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (PassesResourceManager) this.passesResourceManagerProvider.get());
    }
}
