package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideTicketsAndPassesLinkManagerFactory implements e<KLinkManager> {
    private final j<EntitlementLinkingConfiguration> entitlementLinkingConfigurationProvider;
    private final EntitlementLinkingModule module;
    private final j<ProfileManager> profileManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketsAndPassesApiClient> ticketsAndPassesApiClientProvider;
    private final j<TicketsAndPassesTmsApiClient> ticketsAndPassesTmsApiClientProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> tnPClientServicesNewRelicCrashHelperProvider;

    private EntitlementLinkingModule_ProvideTicketsAndPassesLinkManagerFactory(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<EntitlementLinkingConfiguration> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5, j<ProfileManager> jVar6) {
        this.module = entitlementLinkingModule;
        this.proxyFactoryProvider = jVar;
        this.entitlementLinkingConfigurationProvider = jVar2;
        this.ticketsAndPassesApiClientProvider = jVar3;
        this.ticketsAndPassesTmsApiClientProvider = jVar4;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar5;
        this.profileManagerProvider = jVar6;
    }

    public static EntitlementLinkingModule_ProvideTicketsAndPassesLinkManagerFactory create(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<EntitlementLinkingConfiguration> jVar2, j<TicketsAndPassesApiClient> jVar3, j<TicketsAndPassesTmsApiClient> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5, j<ProfileManager> jVar6) {
        return new EntitlementLinkingModule_ProvideTicketsAndPassesLinkManagerFactory(entitlementLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static KLinkManager provideTicketsAndPassesLinkManager(EntitlementLinkingModule entitlementLinkingModule, ProxyFactory proxyFactory, EntitlementLinkingConfiguration entitlementLinkingConfiguration, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, ProfileManager profileManager) {
        return (KLinkManager) i.e(entitlementLinkingModule.provideTicketsAndPassesLinkManager(proxyFactory, entitlementLinkingConfiguration, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, tnPClientServicesNewRelicCrashHelper, profileManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KLinkManager m50get() {
        return provideTicketsAndPassesLinkManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (EntitlementLinkingConfiguration) this.entitlementLinkingConfigurationProvider.get(), (TicketsAndPassesApiClient) this.ticketsAndPassesApiClientProvider.get(), (TicketsAndPassesTmsApiClient) this.ticketsAndPassesTmsApiClientProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
