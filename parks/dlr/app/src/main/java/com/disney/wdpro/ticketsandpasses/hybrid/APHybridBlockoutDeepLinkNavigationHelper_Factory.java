package com.disney.wdpro.ticketsandpasses.hybrid;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class APHybridBlockoutDeepLinkNavigationHelper_Factory implements e<APHybridBlockoutDeepLinkNavigationHelper> {
    private final j<CommerceHybridEnvironment> commerceHybridEnvironmentProvider;
    private final j<Context> contextProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private APHybridBlockoutDeepLinkNavigationHelper_Factory(j<Context> jVar, j<TicketsAndPassesConfiguration> jVar2, j<CommerceHybridEnvironment> jVar3, j<CouchbaseResourceManager> jVar4) {
        this.contextProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.commerceHybridEnvironmentProvider = jVar3;
        this.couchbaseResourceManagerProvider = jVar4;
    }

    public static APHybridBlockoutDeepLinkNavigationHelper_Factory create(j<Context> jVar, j<TicketsAndPassesConfiguration> jVar2, j<CommerceHybridEnvironment> jVar3, j<CouchbaseResourceManager> jVar4) {
        return new APHybridBlockoutDeepLinkNavigationHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static APHybridBlockoutDeepLinkNavigationHelper newInstance(Context context, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CommerceHybridEnvironment commerceHybridEnvironment, CouchbaseResourceManager couchbaseResourceManager) {
        return new APHybridBlockoutDeepLinkNavigationHelper(context, ticketsAndPassesConfiguration, commerceHybridEnvironment, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APHybridBlockoutDeepLinkNavigationHelper m33get() {
        return newInstance((Context) this.contextProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (CommerceHybridEnvironment) this.commerceHybridEnvironmentProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
