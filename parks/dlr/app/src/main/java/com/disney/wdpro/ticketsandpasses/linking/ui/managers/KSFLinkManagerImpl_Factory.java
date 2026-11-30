package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class KSFLinkManagerImpl_Factory implements e<KSFLinkManagerImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesApiClient> ticketsAndPassesApiClientProvider;
    private final j<EntitlementLinkingConfiguration> ticketsAndPassesConfigurationProvider;

    private KSFLinkManagerImpl_Factory(j<TicketsAndPassesApiClient> jVar, j<EntitlementLinkingConfiguration> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        this.ticketsAndPassesApiClientProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static KSFLinkManagerImpl_Factory create(j<TicketsAndPassesApiClient> jVar, j<EntitlementLinkingConfiguration> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        return new KSFLinkManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static KSFLinkManagerImpl newInstance(TicketsAndPassesApiClient ticketsAndPassesApiClient, EntitlementLinkingConfiguration entitlementLinkingConfiguration, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new KSFLinkManagerImpl(ticketsAndPassesApiClient, entitlementLinkingConfiguration, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KSFLinkManagerImpl m54get() {
        return newInstance((TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (EntitlementLinkingConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
