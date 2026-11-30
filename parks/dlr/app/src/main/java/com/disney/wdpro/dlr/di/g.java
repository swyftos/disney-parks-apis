package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g implements tk0.e<la> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final a module;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private g(a aVar, tk0.j<Context> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<com.disney.wdpro.dlr.l> jVar3, tk0.j<DLRSecretConfig> jVar4, tk0.j<GlobalResourceManager> jVar5) {
        this.module = aVar;
        this.contextProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.dlrNavigationEntriesProvider = jVar3;
        this.dlrSecretConfigProvider = jVar4;
        this.globalResourceManagerProvider = jVar5;
    }

    public static g a(a aVar, tk0.j<Context> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<com.disney.wdpro.dlr.l> jVar3, tk0.j<DLRSecretConfig> jVar4, tk0.j<GlobalResourceManager> jVar5) {
        return new g(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static la c(a aVar, Context context, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, com.disney.wdpro.dlr.l lVar, DLRSecretConfig dLRSecretConfig, GlobalResourceManager globalResourceManager) {
        return (la) tk0.i.e(aVar.f(context, ticketsAndPassesConfiguration, lVar, dLRSecretConfig, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public la get() {
        return c(this.module, (Context) this.contextProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
