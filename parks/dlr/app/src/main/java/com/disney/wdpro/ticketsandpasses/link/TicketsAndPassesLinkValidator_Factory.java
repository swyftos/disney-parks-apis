package com.disney.wdpro.ticketsandpasses.link;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesLinkValidator_Factory implements e<TicketsAndPassesLinkValidator> {
    private final j<a> appVersionUtilsProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<LinkingHelper> linkingHelperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private TicketsAndPassesLinkValidator_Factory(j<RemoteConfiguration> jVar, j<n> jVar2, j<TicketsAndPassesConfiguration> jVar3, j<LinkingHelper> jVar4, j<a> jVar5, j<LinkResourceManager> jVar6) {
        this.remoteConfigurationProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.ticketsAndPassesConfigurationProvider = jVar3;
        this.linkingHelperProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
        this.linkResourceManagerProvider = jVar6;
    }

    public static TicketsAndPassesLinkValidator_Factory create(j<RemoteConfiguration> jVar, j<n> jVar2, j<TicketsAndPassesConfiguration> jVar3, j<LinkingHelper> jVar4, j<a> jVar5, j<LinkResourceManager> jVar6) {
        return new TicketsAndPassesLinkValidator_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static TicketsAndPassesLinkValidator newInstance(RemoteConfiguration remoteConfiguration, n nVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, LinkingHelper linkingHelper, a aVar, LinkResourceManager linkResourceManager) {
        return new TicketsAndPassesLinkValidator(remoteConfiguration, nVar, ticketsAndPassesConfiguration, linkingHelper, aVar, linkResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesLinkValidator m34get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (LinkingHelper) this.linkingHelperProvider.get(), (a) this.appVersionUtilsProvider.get(), (LinkResourceManager) this.linkResourceManagerProvider.get());
    }
}
