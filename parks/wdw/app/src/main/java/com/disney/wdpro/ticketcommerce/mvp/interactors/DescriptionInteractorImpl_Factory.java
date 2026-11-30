package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class DescriptionInteractorImpl_Factory implements jm0.e<DescriptionInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<LexvasApiClient> lexvasApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketSalesScriptletApiClient> ticketSalesScriptletApiClientProvider;
    private final j<x> timeProvider;

    private DescriptionInteractorImpl_Factory(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ProfileManager> jVar5, j<x> jVar6, j<o> jVar7) {
        this.lexvasApiClientProvider = jVar;
        this.ticketSalesScriptletApiClientProvider = jVar2;
        this.ticketCommerceConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
        this.timeProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static DescriptionInteractorImpl_Factory create(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ProfileManager> jVar5, j<x> jVar6, j<o> jVar7) {
        return new DescriptionInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DescriptionInteractorImpl newInstance(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, o oVar) {
        return new DescriptionInteractorImpl(lexvasApiClient, ticketSalesScriptletApiClient, ticketCommerceConfiguration, authenticationManager, profileManager, xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DescriptionInteractorImpl m35get() {
        return newInstance((LexvasApiClient) this.lexvasApiClientProvider.get(), (TicketSalesScriptletApiClient) this.ticketSalesScriptletApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
