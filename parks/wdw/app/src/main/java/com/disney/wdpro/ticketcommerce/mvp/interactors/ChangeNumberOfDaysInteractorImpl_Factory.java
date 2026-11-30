package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeNumberOfDaysInteractorImpl_Factory implements jm0.e<ChangeNumberOfDaysInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<CreateTicketOrderInteractor> createTicketOrderInteractorProvider;
    private final j<ImportantDetailsInteractor> importantDetailsInteractorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketModsScriptletApiClient> ticketModsScriptletApiClientProvider;
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final j<x> timeProvider;

    private ChangeNumberOfDaysInteractorImpl_Factory(j<TicketCommerceConfiguration> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<TicketModsScriptletApiClient> jVar5, j<CreateTicketOrderInteractor> jVar6, j<ImportantDetailsInteractor> jVar7, j<TicketModsUpgradesDataManager> jVar8, j<CouchbaseResourceManager> jVar9) {
        this.ticketCommerceConfigurationProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.ticketModsScriptletApiClientProvider = jVar5;
        this.createTicketOrderInteractorProvider = jVar6;
        this.importantDetailsInteractorProvider = jVar7;
        this.ticketModsUpgradesDataManagerProvider = jVar8;
        this.couchbaseResourceManagerProvider = jVar9;
    }

    public static ChangeNumberOfDaysInteractorImpl_Factory create(j<TicketCommerceConfiguration> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<TicketModsScriptletApiClient> jVar5, j<CreateTicketOrderInteractor> jVar6, j<ImportantDetailsInteractor> jVar7, j<TicketModsUpgradesDataManager> jVar8, j<CouchbaseResourceManager> jVar9) {
        return new ChangeNumberOfDaysInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static ChangeNumberOfDaysInteractorImpl newInstance(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, TicketModsScriptletApiClient ticketModsScriptletApiClient, CreateTicketOrderInteractor createTicketOrderInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        return new ChangeNumberOfDaysInteractorImpl(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, createTicketOrderInteractor, importantDetailsInteractor, ticketModsUpgradesDataManager, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeNumberOfDaysInteractorImpl m30get() {
        return newInstance((TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (TicketModsScriptletApiClient) this.ticketModsScriptletApiClientProvider.get(), (CreateTicketOrderInteractor) this.createTicketOrderInteractorProvider.get(), (ImportantDetailsInteractor) this.importantDetailsInteractorProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
