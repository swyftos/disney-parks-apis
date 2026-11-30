package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.utils.KModelFactory;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class KConfigureTicketsInteractorImpl_Factory implements jm0.e<KConfigureTicketsInteractorImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<DescriptionInteractor> descriptionInteractorProvider;
    private final j<ImportantDetailsInteractor> importantDetailsInteractorProvider;
    private final j<KModelFactory> kModelFactoryProvider;
    private final j<LexvasApiClient> lexvasApiClientProvider;
    private final j<ParkHoursScheduleRepository> parkHoursScheduleRepositoryProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketSalesScriptletApiClient> ticketSalesScriptletApiClientProvider;
    private final j<x> timeProvider;

    private KConfigureTicketsInteractorImpl_Factory(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ImportantDetailsInteractor> jVar5, j<DescriptionInteractor> jVar6, j<x> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridConfiguration> jVar11, j<ProfileManager> jVar12, j<KModelFactory> jVar13, j<ParkHoursScheduleRepository> jVar14) {
        this.lexvasApiClientProvider = jVar;
        this.ticketSalesScriptletApiClientProvider = jVar2;
        this.ticketCommerceConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.importantDetailsInteractorProvider = jVar5;
        this.descriptionInteractorProvider = jVar6;
        this.timeProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.commerceHybridConfigurationProvider = jVar11;
        this.profileManagerProvider = jVar12;
        this.kModelFactoryProvider = jVar13;
        this.parkHoursScheduleRepositoryProvider = jVar14;
    }

    public static KConfigureTicketsInteractorImpl_Factory create(j<LexvasApiClient> jVar, j<TicketSalesScriptletApiClient> jVar2, j<TicketCommerceConfiguration> jVar3, j<AuthenticationManager> jVar4, j<ImportantDetailsInteractor> jVar5, j<DescriptionInteractor> jVar6, j<x> jVar7, j<o> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridConfiguration> jVar11, j<ProfileManager> jVar12, j<KModelFactory> jVar13, j<ParkHoursScheduleRepository> jVar14) {
        return new KConfigureTicketsInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static KConfigureTicketsInteractorImpl newInstance(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ImportantDetailsInteractor importantDetailsInteractor, DescriptionInteractor descriptionInteractor, x xVar, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CommerceHybridConfiguration commerceHybridConfiguration, ProfileManager profileManager, KModelFactory kModelFactory, ParkHoursScheduleRepository parkHoursScheduleRepository) {
        return new KConfigureTicketsInteractorImpl(lexvasApiClient, ticketSalesScriptletApiClient, ticketCommerceConfiguration, authenticationManager, importantDetailsInteractor, descriptionInteractor, xVar, oVar, remoteConfiguration, aVar, commerceHybridConfiguration, profileManager, kModelFactory, parkHoursScheduleRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KConfigureTicketsInteractorImpl m38get() {
        return newInstance((LexvasApiClient) this.lexvasApiClientProvider.get(), (TicketSalesScriptletApiClient) this.ticketSalesScriptletApiClientProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ImportantDetailsInteractor) this.importantDetailsInteractorProvider.get(), (DescriptionInteractor) this.descriptionInteractorProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (KModelFactory) this.kModelFactoryProvider.get(), (ParkHoursScheduleRepository) this.parkHoursScheduleRepositoryProvider.get());
    }
}
