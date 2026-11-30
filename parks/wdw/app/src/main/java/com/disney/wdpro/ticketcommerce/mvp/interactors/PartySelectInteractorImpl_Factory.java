package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class PartySelectInteractorImpl_Factory implements jm0.e<PartySelectInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<ImportantDetailsInteractor> importantDetailsInteractorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketModsScriptletApiClient> ticketModsScriptletApiClientProvider;
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final j<x> timeProvider;

    private PartySelectInteractorImpl_Factory(j<TicketModsScriptletApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<x> jVar5, j<ImportantDetailsInteractor> jVar6, j<TicketModsUpgradesDataManager> jVar7, j<AvatarApiClient> jVar8, j<RemoteConfiguration> jVar9, j<CouchbaseResourceManager> jVar10) {
        this.ticketModsScriptletApiClientProvider = jVar;
        this.ticketCommerceConfigurationProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.timeProvider = jVar5;
        this.importantDetailsInteractorProvider = jVar6;
        this.ticketModsUpgradesDataManagerProvider = jVar7;
        this.avatarApiClientProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.couchbaseResourceManagerProvider = jVar10;
    }

    public static PartySelectInteractorImpl_Factory create(j<TicketModsScriptletApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<x> jVar5, j<ImportantDetailsInteractor> jVar6, j<TicketModsUpgradesDataManager> jVar7, j<AvatarApiClient> jVar8, j<RemoteConfiguration> jVar9, j<CouchbaseResourceManager> jVar10) {
        return new PartySelectInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static PartySelectInteractorImpl newInstance(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, AvatarApiClient avatarApiClient, RemoteConfiguration remoteConfiguration, CouchbaseResourceManager couchbaseResourceManager) {
        return new PartySelectInteractorImpl(ticketModsScriptletApiClient, ticketCommerceConfiguration, authenticationManager, profileManager, xVar, importantDetailsInteractor, ticketModsUpgradesDataManager, avatarApiClient, remoteConfiguration, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectInteractorImpl m39get() {
        return newInstance((TicketModsScriptletApiClient) this.ticketModsScriptletApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (ImportantDetailsInteractor) this.importantDetailsInteractorProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
