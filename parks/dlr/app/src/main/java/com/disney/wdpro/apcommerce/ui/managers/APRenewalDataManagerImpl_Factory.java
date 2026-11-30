package com.disney.wdpro.apcommerce.ui.managers;

import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APRenewalDataManagerImpl_Factory implements tk0.e<APRenewalDataManagerImpl> {
    private final tk0.j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final tk0.j<APCommerceResourceProvider> apCommerceResourceProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<AvatarApiClient> avatarApiClientProvider;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final tk0.j<PassesResourceManager> passesResourceManagerProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final tk0.j<x> timeProvider;

    private APRenewalDataManagerImpl_Factory(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<ProfileManager> jVar4, tk0.j<AvatarApiClient> jVar5, tk0.j<APCommerceResourceProvider> jVar6, tk0.j<x> jVar7, tk0.j<RemoteConfiguration> jVar8, tk0.j<com.disney.wdpro.commons.j> jVar9, tk0.j<GlobalResourceManager> jVar10, tk0.j<PassesResourceManager> jVar11) {
        this.ticketsAndPassesTmsApiClientProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.avatarApiClientProvider = jVar5;
        this.apCommerceResourceProvider = jVar6;
        this.timeProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.commonsEnvironmentProvider = jVar9;
        this.globalResourceManagerProvider = jVar10;
        this.passesResourceManagerProvider = jVar11;
    }

    public static APRenewalDataManagerImpl_Factory create(tk0.j<TicketsAndPassesTmsApiClient> jVar, tk0.j<APCommerceConfiguration> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<ProfileManager> jVar4, tk0.j<AvatarApiClient> jVar5, tk0.j<APCommerceResourceProvider> jVar6, tk0.j<x> jVar7, tk0.j<RemoteConfiguration> jVar8, tk0.j<com.disney.wdpro.commons.j> jVar9, tk0.j<GlobalResourceManager> jVar10, tk0.j<PassesResourceManager> jVar11) {
        return new APRenewalDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static APRenewalDataManagerImpl newInstance(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager, AvatarApiClient avatarApiClient, APCommerceResourceProvider aPCommerceResourceProvider, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, GlobalResourceManager globalResourceManager, PassesResourceManager passesResourceManager) {
        return new APRenewalDataManagerImpl(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, fVar, profileManager, avatarApiClient, aPCommerceResourceProvider, xVar, remoteConfiguration, jVar, globalResourceManager, passesResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APRenewalDataManagerImpl m226get() {
        return newInstance((TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (APCommerceConfiguration) this.apCommerceConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (APCommerceResourceProvider) this.apCommerceResourceProvider.get(), (x) this.timeProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (PassesResourceManager) this.passesResourceManagerProvider.get());
    }
}
