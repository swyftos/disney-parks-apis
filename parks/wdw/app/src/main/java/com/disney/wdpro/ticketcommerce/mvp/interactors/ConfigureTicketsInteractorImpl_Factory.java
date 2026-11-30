package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class ConfigureTicketsInteractorImpl_Factory implements jm0.e<ConfigureTicketsInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<DescriptionInteractor> descriptionInteractorProvider;
    private final j<ImportantDetailsInteractor> importantDetailsInteractorProvider;
    private final j<LexvasApiClient> lexvasApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketSalesScriptletApiClient> ticketSalesScriptletApiClientProvider;
    private final j<x> timeProvider;

    private ConfigureTicketsInteractorImpl_Factory(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ProfileManager> jVar5, j<ImportantDetailsInteractor> jVar6, j<DescriptionInteractor> jVar7, j<x> jVar8, j<o> jVar9, j<RemoteConfiguration> jVar10, j<CommerceHybridConfiguration> jVar11) {
        this.lexvasApiClientProvider = jVar;
        this.ticketSalesScriptletApiClientProvider = jVar2;
        this.ticketCommerceConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
        this.importantDetailsInteractorProvider = jVar6;
        this.descriptionInteractorProvider = jVar7;
        this.timeProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.commerceHybridConfigurationProvider = jVar11;
    }

    public static ConfigureTicketsInteractorImpl_Factory create(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ProfileManager> jVar5, j<ImportantDetailsInteractor> jVar6, j<DescriptionInteractor> jVar7, j<x> jVar8, j<o> jVar9, j<RemoteConfiguration> jVar10, j<CommerceHybridConfiguration> jVar11) {
        return new ConfigureTicketsInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static ConfigureTicketsInteractorImpl newInstance(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, ImportantDetailsInteractor importantDetailsInteractor, DescriptionInteractor descriptionInteractor, x xVar, o oVar, RemoteConfiguration remoteConfiguration, CommerceHybridConfiguration commerceHybridConfiguration) {
        return new ConfigureTicketsInteractorImpl(lexvasApiClient, ticketSalesScriptletApiClient, ticketCommerceConfiguration, authenticationManager, profileManager, importantDetailsInteractor, descriptionInteractor, xVar, oVar, remoteConfiguration, commerceHybridConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigureTicketsInteractorImpl m33get() {
        return newInstance((LexvasApiClient) this.lexvasApiClientProvider.get(), (TicketSalesScriptletApiClient) this.ticketSalesScriptletApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ImportantDetailsInteractor) this.importantDetailsInteractorProvider.get(), (DescriptionInteractor) this.descriptionInteractorProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
    }
}
