package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideTicketsAndPassesValidatorFactory implements tk0.e<y70.d> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<CommerceLinkingRepository> commerceLinkingRepositoryProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;
    private final TicketsAndPassesModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private TicketsAndPassesModule_ProvideTicketsAndPassesValidatorFactory(TicketsAndPassesModule ticketsAndPassesModule, j<RemoteConfiguration> jVar, j<LinkingHelper> jVar2, j<n> jVar3, j<TicketsAndPassesConfiguration> jVar4, j<CommerceLinkingRepository> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<LinkResourceManager> jVar7) {
        this.module = ticketsAndPassesModule;
        this.remoteConfigurationProvider = jVar;
        this.linkingHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.ticketsAndPassesConfigurationProvider = jVar4;
        this.commerceLinkingRepositoryProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.linkResourceManagerProvider = jVar7;
    }

    public static TicketsAndPassesModule_ProvideTicketsAndPassesValidatorFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<RemoteConfiguration> jVar, j<LinkingHelper> jVar2, j<n> jVar3, j<TicketsAndPassesConfiguration> jVar4, j<CommerceLinkingRepository> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<LinkResourceManager> jVar7) {
        return new TicketsAndPassesModule_ProvideTicketsAndPassesValidatorFactory(ticketsAndPassesModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static y70.d provideTicketsAndPassesValidator(TicketsAndPassesModule ticketsAndPassesModule, RemoteConfiguration remoteConfiguration, LinkingHelper linkingHelper, n nVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CommerceLinkingRepository commerceLinkingRepository, com.disney.wdpro.commons.utils.a aVar, LinkResourceManager linkResourceManager) {
        return (y70.d) tk0.i.e(ticketsAndPassesModule.provideTicketsAndPassesValidator(remoteConfiguration, linkingHelper, nVar, ticketsAndPassesConfiguration, commerceLinkingRepository, aVar, linkResourceManager));
    }

    public y70.d get() {
        return provideTicketsAndPassesValidator(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (CommerceLinkingRepository) this.commerceLinkingRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
