package com.disney.wdpro.ticketsandpasses.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.hybrid.APHybridBlockoutDeepLinkNavigationHelper;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideTicketsAndPassesDeepLinksFactory implements tk0.e<a0> {
    private final j<APHybridBlockoutDeepLinkNavigationHelper> apHybridBlockoutDeepLinkNavigationHelperProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<CommerceHybridEnvironment> commerceHybridEnvironmentProvider;
    private final j<Context> contextProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final TicketsAndPassesModule module;
    private final j<PersistenceManager> persistenceManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<TicketsAndPassesNavigationEntriesProvider> ticketsAndPassesNavigationEntriesProvider;

    private TicketsAndPassesModule_ProvideTicketsAndPassesDeepLinksFactory(TicketsAndPassesModule ticketsAndPassesModule, j<Context> jVar, j<TicketsAndPassesNavigationEntriesProvider> jVar2, j<APHybridBlockoutDeepLinkNavigationHelper> jVar3, j<TicketsAndPassesConfiguration> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<CouchbaseResourceManager> jVar7, j<CommerceHybridEnvironment> jVar8, j<PersistenceManager> jVar9, j<com.disney.wdpro.httpclient.authentication.f> jVar10) {
        this.module = ticketsAndPassesModule;
        this.contextProvider = jVar;
        this.ticketsAndPassesNavigationEntriesProvider = jVar2;
        this.apHybridBlockoutDeepLinkNavigationHelperProvider = jVar3;
        this.ticketsAndPassesConfigurationProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.couchbaseResourceManagerProvider = jVar7;
        this.commerceHybridEnvironmentProvider = jVar8;
        this.persistenceManagerProvider = jVar9;
        this.authenticationManagerProvider = jVar10;
    }

    public static TicketsAndPassesModule_ProvideTicketsAndPassesDeepLinksFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<Context> jVar, j<TicketsAndPassesNavigationEntriesProvider> jVar2, j<APHybridBlockoutDeepLinkNavigationHelper> jVar3, j<TicketsAndPassesConfiguration> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6, j<CouchbaseResourceManager> jVar7, j<CommerceHybridEnvironment> jVar8, j<PersistenceManager> jVar9, j<com.disney.wdpro.httpclient.authentication.f> jVar10) {
        return new TicketsAndPassesModule_ProvideTicketsAndPassesDeepLinksFactory(ticketsAndPassesModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static a0 provideTicketsAndPassesDeepLinks(TicketsAndPassesModule ticketsAndPassesModule, Context context, TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, APHybridBlockoutDeepLinkNavigationHelper aPHybridBlockoutDeepLinkNavigationHelper, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CouchbaseResourceManager couchbaseResourceManager, CommerceHybridEnvironment commerceHybridEnvironment, PersistenceManager persistenceManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (a0) tk0.i.e(ticketsAndPassesModule.provideTicketsAndPassesDeepLinks(context, ticketsAndPassesNavigationEntriesProvider, aPHybridBlockoutDeepLinkNavigationHelper, ticketsAndPassesConfiguration, remoteConfiguration, aVar, couchbaseResourceManager, commerceHybridEnvironment, persistenceManager, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m30get() {
        return provideTicketsAndPassesDeepLinks(this.module, (Context) this.contextProvider.get(), (TicketsAndPassesNavigationEntriesProvider) this.ticketsAndPassesNavigationEntriesProvider.get(), (APHybridBlockoutDeepLinkNavigationHelper) this.apHybridBlockoutDeepLinkNavigationHelperProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (CommerceHybridEnvironment) this.commerceHybridEnvironmentProvider.get(), (PersistenceManager) this.persistenceManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
