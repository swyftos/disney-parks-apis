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
public final class ChangeDatesInteractorImpl_Factory implements jm0.e<ChangeDatesInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CalendarInteractor> calendarInteractorProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<CreateTicketOrderInteractor> createTicketOrderInteractorProvider;
    private final j<ImportantDetailsInteractor> importantDetailsInteractorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketModsScriptletApiClient> ticketModsScriptletApiClientProvider;
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final j<x> timeProvider;

    private ChangeDatesInteractorImpl_Factory(j<TicketModsScriptletApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<CalendarInteractor> jVar5, j<x> jVar6, j<CreateTicketOrderInteractor> jVar7, j<ImportantDetailsInteractor> jVar8, j<TicketModsUpgradesDataManager> jVar9, j<CouchbaseResourceManager> jVar10) {
        this.ticketModsScriptletApiClientProvider = jVar;
        this.ticketCommerceConfigurationProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.calendarInteractorProvider = jVar5;
        this.timeProvider = jVar6;
        this.createTicketOrderInteractorProvider = jVar7;
        this.importantDetailsInteractorProvider = jVar8;
        this.ticketModsUpgradesDataManagerProvider = jVar9;
        this.couchbaseResourceManagerProvider = jVar10;
    }

    public static ChangeDatesInteractorImpl_Factory create(j<TicketModsScriptletApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<CalendarInteractor> jVar5, j<x> jVar6, j<CreateTicketOrderInteractor> jVar7, j<ImportantDetailsInteractor> jVar8, j<TicketModsUpgradesDataManager> jVar9, j<CouchbaseResourceManager> jVar10) {
        return new ChangeDatesInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static ChangeDatesInteractorImpl newInstance(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, CalendarInteractor calendarInteractor, x xVar, CreateTicketOrderInteractor createTicketOrderInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        return new ChangeDatesInteractorImpl(ticketModsScriptletApiClient, ticketCommerceConfiguration, authenticationManager, profileManager, calendarInteractor, xVar, createTicketOrderInteractor, importantDetailsInteractor, ticketModsUpgradesDataManager, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeDatesInteractorImpl m29get() {
        return newInstance((TicketModsScriptletApiClient) this.ticketModsScriptletApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (CalendarInteractor) this.calendarInteractorProvider.get(), (x) this.timeProvider.get(), (CreateTicketOrderInteractor) this.createTicketOrderInteractorProvider.get(), (ImportantDetailsInteractor) this.importantDetailsInteractorProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
