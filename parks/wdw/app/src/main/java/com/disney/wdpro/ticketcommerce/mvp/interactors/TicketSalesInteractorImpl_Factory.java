package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketSalesInteractorImpl_Factory implements jm0.e<TicketSalesInteractorImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DescriptionInteractor> descriptionInteractorProvider;
    private final j<LexvasApiClient> lexvasApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketSalesScriptletApiClient> ticketSalesScriptletApiClientProvider;
    private final j<x> timeProvider;
    private final j<UserApiClient> userApiClientProvider;

    private TicketSalesInteractorImpl_Factory(j<LexvasApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<x> jVar4, j<TicketSalesScriptletApiClient> jVar5, j<DescriptionInteractor> jVar6, j<ProfileManager> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<UserApiClient> jVar11) {
        this.lexvasApiClientProvider = jVar;
        this.ticketCommerceConfigurationProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.ticketSalesScriptletApiClientProvider = jVar5;
        this.descriptionInteractorProvider = jVar6;
        this.profileManagerProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.userApiClientProvider = jVar11;
    }

    public static TicketSalesInteractorImpl_Factory create(j<LexvasApiClient> jVar, j<TicketCommerceConfiguration> jVar2, j<AuthenticationManager> jVar3, j<x> jVar4, j<TicketSalesScriptletApiClient> jVar5, j<DescriptionInteractor> jVar6, j<ProfileManager> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<UserApiClient> jVar11) {
        return new TicketSalesInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static TicketSalesInteractorImpl newInstance(LexvasApiClient lexvasApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, x xVar, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, DescriptionInteractor descriptionInteractor, ProfileManager profileManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UserApiClient userApiClient) {
        return new TicketSalesInteractorImpl(lexvasApiClient, ticketCommerceConfiguration, authenticationManager, xVar, ticketSalesScriptletApiClient, descriptionInteractor, profileManager, oVar, remoteConfiguration, aVar, userApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesInteractorImpl m41get() {
        return newInstance((LexvasApiClient) this.lexvasApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (TicketSalesScriptletApiClient) this.ticketSalesScriptletApiClientProvider.get(), (DescriptionInteractor) this.descriptionInteractorProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UserApiClient) this.userApiClientProvider.get());
    }
}
