package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class CreateTicketOrderInteractorImpl_Factory implements jm0.e<CreateTicketOrderInteractorImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final j<x> timeProvider;

    private CreateTicketOrderInteractorImpl_Factory(j<TicketCommerceConfiguration> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<TicketModsUpgradesDataManager> jVar5, j<CommerceHybridConfiguration> jVar6) {
        this.ticketCommerceConfigurationProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.ticketModsUpgradesDataManagerProvider = jVar5;
        this.commerceHybridConfigurationProvider = jVar6;
    }

    public static CreateTicketOrderInteractorImpl_Factory create(j<TicketCommerceConfiguration> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<TicketModsUpgradesDataManager> jVar5, j<CommerceHybridConfiguration> jVar6) {
        return new CreateTicketOrderInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CreateTicketOrderInteractorImpl newInstance(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CommerceHybridConfiguration commerceHybridConfiguration) {
        return new CreateTicketOrderInteractorImpl(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsUpgradesDataManager, commerceHybridConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreateTicketOrderInteractorImpl m34get() {
        return newInstance((TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
    }
}
