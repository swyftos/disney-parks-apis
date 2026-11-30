package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final tk0.j<TicketsAndPassesNavigationEntriesProvider> ticketsAndPassesNavigationEntriesProvider;

    private b(tk0.j<TicketsAndPassesNavigationEntriesProvider> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<Context> jVar3, tk0.j<DLRSecretConfig> jVar4, tk0.j<GlobalResourceManager> jVar5) {
        this.ticketsAndPassesNavigationEntriesProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.contextProvider = jVar3;
        this.dlrSecretConfigProvider = jVar4;
        this.globalResourceManagerProvider = jVar5;
    }

    public static b a(tk0.j<TicketsAndPassesNavigationEntriesProvider> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<Context> jVar3, tk0.j<DLRSecretConfig> jVar4, tk0.j<GlobalResourceManager> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, sk0.a<TicketsAndPassesConfiguration> aVar, Context context, DLRSecretConfig dLRSecretConfig, GlobalResourceManager globalResourceManager) {
        return new a(ticketsAndPassesNavigationEntriesProvider, aVar, context, dLRSecretConfig, globalResourceManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((TicketsAndPassesNavigationEntriesProvider) this.ticketsAndPassesNavigationEntriesProvider.get(), tk0.d.c(this.ticketsAndPassesConfigurationProvider), (Context) this.contextProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
